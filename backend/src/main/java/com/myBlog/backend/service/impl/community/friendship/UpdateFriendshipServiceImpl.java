package com.myBlog.backend.service.impl.community.friendship;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.myBlog.backend.mapper.FriendshipMapper;
import com.myBlog.backend.mapper.UserMapper;
import com.myBlog.backend.pojo.Friendship;
import com.myBlog.backend.pojo.User;
import com.myBlog.backend.service.community.friendship.UpdateFriendshipService;
import com.myBlog.backend.service.impl.utils.UserDetailsImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class UpdateFriendshipServiceImpl implements UpdateFriendshipService {
    @Autowired
    private FriendshipMapper friendshipMapper;
    @Autowired
    private UserMapper userMapper;

    @Override
    public Map<String, String> followFriendship(Map<String, String> data) {
        UsernamePasswordAuthenticationToken authenticationToken =
                (UsernamePasswordAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl loginUser = (UserDetailsImpl) authenticationToken.getPrincipal();
        User user = loginUser.getUser();

        Map<String, String> map = new HashMap<>();
        int userId = user.getId();
        int followId = Integer.parseInt(data.get("user_id"));

        User follow = userMapper.selectById(followId);
        if (follow == null) {
            map.put("error_message", "目标用户不存在");
            return map;
        }
        if (followId == userId) {
            map.put("error_message", "不可关注自己");
            return map;
        }

        QueryWrapper<Friendship> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId).eq("follow_id", followId);
        Friendship friendship = friendshipMapper.selectOne(queryWrapper);
        if (friendship != null) {
            map.put("error_message", "已经关注该用户！");
            return map;
        }

        Friendship newFriendship = new Friendship(
                null,
                userId,
                followId
        );
        friendshipMapper.insert(newFriendship);
        map.put("error_message", "success");
        return map;
    }

    @Override
    public Map<String, String> unfollowFriendship(Map<String, String> data) {
        UsernamePasswordAuthenticationToken authenticationToken =
                (UsernamePasswordAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl loginUser = (UserDetailsImpl) authenticationToken.getPrincipal();
        User user = loginUser.getUser();

        Map<String, String> map = new HashMap<>();
        int userId = user.getId();
        int followId = Integer.parseInt(data.get("user_id"));

        User follow = userMapper.selectById(followId);
        if (follow == null) {
            map.put("error_message", "目标用户不存在");
            return map;
        }

        QueryWrapper<Friendship> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId).eq("follow_id", followId);
        Friendship friendship = friendshipMapper.selectOne(queryWrapper);
        if (friendship == null) {
            map.put("error_message", "当前并未关注该用户！");
            return map;
        }

        friendshipMapper.delete(queryWrapper);
        map.put("error_message", "success");
        return map;
    }
}
