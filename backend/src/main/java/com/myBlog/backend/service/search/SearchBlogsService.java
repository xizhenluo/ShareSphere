package com.myBlog.backend.service.search;

import com.alibaba.fastjson2.JSONObject;

import java.util.List;
import java.util.Map;

public interface SearchBlogsService {
    List<JSONObject> searchBlogs(Map<String, String> data);
}
