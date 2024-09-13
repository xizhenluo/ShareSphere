package com.myBlog.backend.service.article;

import com.alibaba.fastjson2.JSONObject;

import java.util.Map;

public interface GetListBlogService {
    JSONObject getListBlog(Map<String, String> data);
    JSONObject getFollowListBlog();
}
