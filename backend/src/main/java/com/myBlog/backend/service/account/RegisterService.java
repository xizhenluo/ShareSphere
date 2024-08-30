package com.myBlog.backend.service.account;

import java.util.Map;

// 该接口用于用户的注册
public interface RegisterService {

    // 用户注册：参数为用户名、密码、确认密码
    Map<String, String> register(String username, String password, String confirmPassword, String email);
}
