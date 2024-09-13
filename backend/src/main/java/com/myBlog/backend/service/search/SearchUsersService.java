package com.myBlog.backend.service.search;

import com.alibaba.fastjson2.JSONObject;

import java.util.List;
import java.util.Map;

public interface SearchUsersService {
    List<JSONObject> searchUsers(Map<String, String> data);
}
