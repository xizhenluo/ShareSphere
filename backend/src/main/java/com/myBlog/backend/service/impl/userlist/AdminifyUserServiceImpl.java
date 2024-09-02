package com.myBlog.backend.service.impl.userlist;

import com.myBlog.backend.mapper.UserMapper;
import com.myBlog.backend.pojo.User;
import com.myBlog.backend.service.impl.utils.UserDetailsImpl;
import com.myBlog.backend.service.userlist.AdminifyUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class AdminifyUserServiceImpl implements AdminifyUserService {

    @Autowired
    private UserMapper userMapper;

    // 该接口传入参数为包含目标用户id的数据集，用于管理员为其授予或剥夺管理员权限
    @Override
    public Map<String, String> adminifyUser(Map<String, String> data) {
        UsernamePasswordAuthenticationToken authenticationToken =
                (UsernamePasswordAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl loginUser = (UserDetailsImpl) authenticationToken.getPrincipal();
        User user = loginUser.getUser();

        int targetId = Integer.parseInt(data.get("user_id"));
        User targetUser = userMapper.selectById(targetId);

        Map<String, String> map = new HashMap<>();

        if (user.getId() != 1) { // 只有1号用户（根管理员）才有资格授予和剥夺权限
            map.put("error_message", "没有根管理员权限");
            return map;
        }

        if (targetId == 1) { // 1号用户为根管理员，无法被删除和剥夺权限;
            map.put("error_message", "不可更改根管理员权限！");
            return map;
        }

        User newUser = new User(
                targetId,
                targetUser.getUsername(),
                targetUser.getPhoto(),
                targetUser.getPassword(),
                true,
                targetUser.getEmail()
        );
        userMapper.updateById(newUser);

        map.put("error_message", "success");
        return map;
    }

    @Override
    public Map<String, String> deadminifyUser(Map<String, String> data) {
        UsernamePasswordAuthenticationToken authenticationToken =
                (UsernamePasswordAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl loginUser = (UserDetailsImpl) authenticationToken.getPrincipal();
        User user = loginUser.getUser();

        int targetId = Integer.parseInt(data.get("user_id"));
        User targetUser = userMapper.selectById(targetId);

        Map<String, String> map = new HashMap<>();

        if (user.getId() != 1) { // 只有1号用户（根管理员）才有资格授予和剥夺权限
            map.put("error_message", "没有根管理员权限");
            return map;
        }

        if (targetId == 1) { // 1号用户为根管理员，无法被删除和剥夺权限;
            map.put("error_message", "不可更改根管理员权限！");
            return map;
        }

        User newUser = new User(
                targetId,
                targetUser.getUsername(),
                targetUser.getPhoto(),
                targetUser.getPassword(),
                false,
                targetUser.getEmail()
        );
        userMapper.updateById(newUser);

        map.put("error_message", "success");
        return map;
    }
}
