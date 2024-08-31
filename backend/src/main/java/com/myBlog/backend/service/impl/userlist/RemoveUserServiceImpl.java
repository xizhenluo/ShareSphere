package com.myBlog.backend.service.impl.userlist;

import com.myBlog.backend.mapper.UserMapper;
import com.myBlog.backend.pojo.User;
import com.myBlog.backend.service.impl.utils.UserDetailsImpl;
import com.myBlog.backend.service.userlist.RemoveUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@Service
public class RemoveUserServiceImpl implements RemoveUserService {
    @Autowired
    UserMapper userMapper;

    @Override
    public Map<String, String> removeUser(Map<String, String> data) {
        UsernamePasswordAuthenticationToken authenticationToken =
                (UsernamePasswordAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl loginUser = (UserDetailsImpl) authenticationToken.getPrincipal();
        User user = loginUser.getUser();

        Map<String, String> map = new HashMap<>();
        int userId = Integer.parseInt(data.get("user_id"));
        User targetUser = userMapper.selectById(userId);

        if (targetUser == null) {
            map.put("error_message", "该用户不存在或已被删除");
            return map;
        }

        if (userId == 1) {
            map.put("error_message", "无法删除根管理员！");
            return map;
        }

        if (!user.getIsAdmin()) {
            map.put("error_message", "没有管理员权限删除该用户！");
            return map;
        }

        if (targetUser.getIsAdmin() && user.getId() != 1) { //除了根管理员以外的所有人都无法删除管理员
            map.put("error_message", "无法删除管理员");
            return map;
        }

        userMapper.deleteById(userId);
        map.put("error_message", "success");
        return map;
    }
}
