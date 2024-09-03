package com.myBlog.backend.service.community.user;

import java.util.Map;

public interface UserInfoService {

    // 用户查看信息：不需要参数
    Map<String, String> getUserInfo(Map<String, String> data);
}

