package com.myBlog.backend.service.impl.community.chat;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.myBlog.backend.mapper.ChatMessageMapper;
import com.myBlog.backend.mapper.UserMapper;
import com.myBlog.backend.pojo.ChatMessage;
import com.myBlog.backend.pojo.User;
import com.myBlog.backend.service.community.chat.ChatService;
import com.myBlog.backend.service.impl.utils.UserDetailsImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ChatServiceImpl implements ChatService {
    @Autowired
    UserMapper userMapper;
    @Autowired
    private ChatMessageMapper chatMessageMapper;

    @Override
    public Map<String, String> sendMessage(Map<String, String> data) {
        UsernamePasswordAuthenticationToken authenticationToken =
                (UsernamePasswordAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl loginUser = (UserDetailsImpl) authenticationToken.getPrincipal();
        User user = loginUser.getUser();

        int senderId = user.getId();
        int receiverId = Integer.parseInt(data.get("receiver_id"));
        String content = data.get("content");

        Map<String, String> map = new HashMap<>();
        if (userMapper.selectById(receiverId) == null) {
            map.put("error_message", "聊天对象不存在");
            return map;
        }
        if (content == null || content.isEmpty()) {
            map.put("error_message","不能发送空消息");
            return map;
        }

        ChatMessage chatMessage = new ChatMessage(
                null,
                senderId,
                receiverId,
                content,
                new Date()
        );
        chatMessageMapper.insert(chatMessage);
        map.put("error_message", "success");
        return map;
    }

    @Override
    public List<ChatMessage> getMessageList(Map<String, String> data) {
        UsernamePasswordAuthenticationToken authenticationToken =
                (UsernamePasswordAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl loginUser = (UserDetailsImpl) authenticationToken.getPrincipal();
        User user = loginUser.getUser();

        int senderId = user.getId();
        int receiverId = Integer.parseInt(data.get("receiver_id"));

        QueryWrapper<ChatMessage> queryWrapper = new QueryWrapper<>();
        queryWrapper.or(queryWrapper1 -> queryWrapper1.eq("sender_id", senderId).eq("receiver_id", receiverId))
                .or(queryWrapper2 -> queryWrapper2.eq("sender_id", receiverId).eq("receiver_id", senderId));
        queryWrapper.orderByAsc("id");

        return chatMessageMapper.selectList(queryWrapper);
    }
}
