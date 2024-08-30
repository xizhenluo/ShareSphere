package com.myBlog.backend.service.impl.account;

import com.myBlog.backend.pojo.User;
import com.myBlog.backend.service.account.LoginService;
import com.myBlog.backend.service.impl.utils.UserDetailsImpl;
import com.myBlog.backend.utils.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class LoginServiceImpl implements LoginService {

    @Autowired
    private AuthenticationManager authenticationManager;

    /*
    用户登录接口只提供getToken()一个方法，接受用户名和密码两个参数，首先封装成一个对象（同时加密密码）并且验证是否可以正常登录。
    如果正常则生成jwt token，并且把成功信息和token返回给用户端
     */
    @Override
    public Map<String, String> getToken(String username, String password) {
        UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(username, password);
        Authentication authentication = authenticationManager.authenticate(authenticationToken);

        UserDetailsImpl loginUser = (UserDetailsImpl) authentication.getPrincipal();
        User user = loginUser.getUser();
        String jwt = JwtUtil.createJWT(user.getId().toString());

        Map<String, String> map = new HashMap<>();
        map.put("error_message", "success");
        map.put("token", jwt);
        map.put("is_admin", user.getIsAdmin().toString()); //成功登录后需要顺便把管理员身份传递给前端
        return map;
    }
}
