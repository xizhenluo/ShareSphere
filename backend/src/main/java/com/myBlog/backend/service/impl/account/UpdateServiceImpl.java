package com.myBlog.backend.service.impl.account;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.myBlog.backend.mapper.UserMapper;
import com.myBlog.backend.pojo.User;
import com.myBlog.backend.service.account.UpdateService;
import com.myBlog.backend.service.impl.utils.UserDetailsImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@Service
public class UpdateServiceImpl implements UpdateService {

    @Autowired
    private UserMapper userMapper; // 涉及对数据库的修改，因此要注入mapper

    @Autowired
    private PasswordEncoder passwordEncoder;

    // 用户信息修改接口提供updateInfo()方法和updatePassword()方法，接受需要修改的数据，修改数据库后返回成功信息给客户端
    @Override
    public Map<String, String> updatePassword(Map<String, String> data) {
        UsernamePasswordAuthenticationToken authenticationToken =
                (UsernamePasswordAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl loginUser = (UserDetailsImpl) authenticationToken.getPrincipal();
        User user = loginUser.getUser();

        String newPassword = data.get("newPassword");
        String confirmPassword = data.get("confirmPassword");

        Map<String, String> map = new HashMap<>();

        if (newPassword == null || newPassword.isEmpty() || confirmPassword == null || confirmPassword.isEmpty()) {
            map.put("error_message", "密码不能为空");
            return map;
        }
        if (newPassword.length() > 30 || confirmPassword.length() > 30) {
            map.put("error_message", "密码长度不能超出30个字符");
            return map;
        }
        if (!newPassword.equals(confirmPassword)) {
            map.put("error_message", "两次输入的密码不一致");
            return map;
        }

        String encodedPassword = passwordEncoder.encode(newPassword);

        User newUser = new User(user.getId(), user.getUsername(), user.getPhoto(), encodedPassword, user.getIsAdmin(), user.getEmail());
        userMapper.updateById(newUser);

        map.put("error_message", "success");
        return map;
    }


    @Override
    public Map<String, String> updateInfo(Map<String, String> data) {
        UsernamePasswordAuthenticationToken authenticationToken =
                (UsernamePasswordAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl loginUser = (UserDetailsImpl) authenticationToken.getPrincipal();
        User user = loginUser.getUser();

        String newUsername = data.get("newUsername");
        String newPhoto = data.get("newPhoto");
        String newEmail = data.get("newEmail");

        Map<String, String> map = new HashMap<>();

        if (newUsername == null) {
            map.put("error_message", "用户名不能为空");
            return map;
        }
        newUsername = newUsername.trim();
        if (newUsername.isEmpty()) {
            map.put("error_message", "用户名不能为空");
            return map;
        }
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", newUsername);
        User sameNameUser = userMapper.selectOne(queryWrapper);
        if (sameNameUser != null && !Objects.equals(sameNameUser.getId(), user.getId())) {
            map.put("error_message", "用户名已存在");
            return map;
        }

        if (newEmail == null || newEmail.isEmpty()) {
            newEmail = "该用户未绑定邮箱";
        }

        if (newPhoto == null || newPhoto.isEmpty()) {
            newPhoto = "https://cdn.acwing.com/media/article/image/2022/08/09/1_1db2488f17-anonymous.png";
        }

        User newUser = new User(user.getId(), newUsername, newPhoto, user.getPassword(), user.getIsAdmin(), newEmail);
        userMapper.updateById(newUser);

        map.put("error_message", "success");
        return map;
    }
}
