package com.myBlog.backend.service.impl.account;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.myBlog.backend.mapper.UserMapper;
import com.myBlog.backend.pojo.User;
import com.myBlog.backend.service.account.RegisterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class RegisterServiceImpl implements RegisterService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /*
    用户注册接口只提供register()一个方法，接收用户名、密码、确认密码、邮箱等参数，经过一些检验逻辑。
    最后在数据库中创建新用户（头像为默认，管理员身份默认为false，密码经过加密），然后把成功信息返回给用户端。
     */
    @Override
    public Map<String, String> register(String username, String password, String confirmPassword, String email) {
        Map<String, String> map = new HashMap<>();
        if (username == null) {
            map.put("error_message", "用户名不能为空");
            return map;
        }
        username = username.trim();
        if (username.isEmpty()) {
            map.put("error_message", "用户名不能为空");
            return map;
        }
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", username);
        List<User> users = userMapper.selectList(queryWrapper);
        if (!users.isEmpty()) {
            map.put("error_message", "用户名已存在");
            return map;
        }


        if (password == null || password.isEmpty() || confirmPassword == null || confirmPassword.isEmpty()) {
            map.put("error_message", "密码不能为空");
            return map;
        }
        if (username.length() > 100) {
            map.put("error_message", "用户名不能超出100个字");
            return map;
        }
        if (password.length() > 30 || confirmPassword.length() > 30) {
            map.put("error_message", "密码长度不能超出30个字符");
            return map;
        }
        if (!password.equals(confirmPassword)) {
            map.put("error_message", "两次输入的密码不一致");
            return map;
        }





        if (email == null || email.isEmpty()) {
            email = "该用户未绑定邮箱";
        }

        String encodedPassword = passwordEncoder.encode(password);

        boolean isAdmin = false;

        String photo = "https://cdn.acwing.com/media/article/image/2022/08/09/1_1db2488f17-anonymous.png";

        User user = new User(null, username, photo, encodedPassword, isAdmin, email);
        userMapper.insert(user);

        map.put("error_message", "success");
        return map;
    }
}
