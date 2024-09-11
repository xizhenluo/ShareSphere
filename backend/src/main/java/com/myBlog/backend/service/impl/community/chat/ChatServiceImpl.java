package com.myBlog.backend.service.impl.community.chat;

import com.alibaba.fastjson2.JSONObject;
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
                new Date(),
                null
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

    @Override
    public Map<String, String> readMessage(Map<String, String> data) { //把chatter发来的未读消息全部已读
        UsernamePasswordAuthenticationToken authenticationToken =
                (UsernamePasswordAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl loginUser = (UserDetailsImpl) authenticationToken.getPrincipal();
        User user = loginUser.getUser();

        int senderId = Integer.parseInt(data.get("sender_id"));
        int receiverId = user.getId();

        Map<String, String> map = new HashMap<>();
        QueryWrapper<ChatMessage> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("sender_id", senderId).eq("receiver_id", receiverId).eq("is_read", false);
        List<ChatMessage> chatMessageList = chatMessageMapper.selectList(queryWrapper);
        for (ChatMessage chatMessage : chatMessageList) {
            ChatMessage newChatMessage = new ChatMessage(
                    chatMessage.getId(),
                    senderId,
                    receiverId,
                    chatMessage.getContent(),
                    chatMessage.getSendTime(),
                    true
            );
            chatMessageMapper.updateById(newChatMessage);
        }
        map.put("error_message", "success");
        return map;
    }

    @Override
    public JSONObject getUnreadSenderList() {
        UsernamePasswordAuthenticationToken authenticationToken =
                (UsernamePasswordAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl loginUser = (UserDetailsImpl) authenticationToken.getPrincipal();
        User user = loginUser.getUser();

        int receiverId = user.getId();

        QueryWrapper<ChatMessage> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("receiver_id", receiverId).eq("is_read", false).orderByDesc("id"); //查询我的所有未读消息 //按照消息id逆序排序（越新越靠前）
        List<ChatMessage> chatMessageList = chatMessageMapper.selectList(queryWrapper);
        int numUnread = chatMessageList.size();

//        System.out.println(receiverId);
//        System.out.println(chatMessageList);

        List<User> unreadSenders= new LinkedList<>();
        Set<Integer> unreadSenderIds = new HashSet<>();
        for (ChatMessage chatMessage : chatMessageList) {
            int senderId = chatMessage.getSenderId();
            if (!unreadSenderIds.contains(senderId)) {
                unreadSenders.add(userMapper.selectById(senderId));
                unreadSenderIds.add(senderId);
            }
        }
//        System.out.println(unreadSenderIds);
//        System.out.println(unreadSenders);

        JSONObject resp = new JSONObject();
        resp.put("unread_senders", unreadSenders);
        resp.put("num_unread_messages", numUnread);

        return resp;
    }
}
