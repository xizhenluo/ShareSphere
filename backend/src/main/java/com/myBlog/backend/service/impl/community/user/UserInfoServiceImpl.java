package com.myBlog.backend.service.impl.community.user;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.myBlog.backend.mapper.FriendshipMapper;
import com.myBlog.backend.mapper.UserMapper;
import com.myBlog.backend.pojo.Friendship;
import com.myBlog.backend.pojo.User;
import com.myBlog.backend.service.community.user.UserInfoService;
import com.myBlog.backend.service.impl.utils.UserDetailsImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserInfoServiceImpl implements UserInfoService {
    @Autowired
    private UserMapper userMapper;

    @Autowired
    private FriendshipMapper friendshipMapper;

    // 用户信息接口只包含getUserInfo()一个方法，接受包含目标用户id的参数，把目标用户的信息和成功信息返回给用户端
    @Override
    public Map<String, String> getUserInfo(Map<String, String> data) {

        int userId = Integer.parseInt(data.get("user_id"));
        User user = userMapper.selectById(userId);

        Map<String, String> map = new HashMap<>();
        if (user == null) {
            map.put("error_message", "访问的用户不存在！");
            return map;
        }

        map.put("id", user.getId().toString());
        map.put("username", user.getUsername());
        map.put("email", user.getEmail());
        map.put("photo", user.getPhoto());
        map.put("is_admin", user.getIsAdmin().toString());
        map.put("error_message", "success");
        return map;
    }

    @Override
    public Map<String, String> getHasFollow(Map<String, String> data) {
        UsernamePasswordAuthenticationToken authentication =
                (UsernamePasswordAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl loginUser = (UserDetailsImpl) authentication.getPrincipal();
        User user = loginUser.getUser();

        Map<String, String> map = new HashMap<>();

        int userId = user.getId();
        int followId = Integer.parseInt(data.get("follow_id"));
        QueryWrapper<Friendship> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId).eq("follow_id", followId).eq("status", false);
        if (friendshipMapper.selectCount(queryWrapper) > 0) {
            map.put("has_followed", "true");
        } else {
            map.put("has_followed", "false");
        }
        map.put("error_message", "success");
        return map;
    }
}
