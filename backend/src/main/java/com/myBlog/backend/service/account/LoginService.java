package com.myBlog.backend.service.account;

import java.util.Map;

public interface LoginService {

    // 用户登录：参数为用户名、密码
    Map<String, String> getToken(String username, String password);
}
