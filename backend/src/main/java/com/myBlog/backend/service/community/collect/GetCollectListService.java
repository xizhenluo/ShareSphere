package com.myBlog.backend.service.community.collect;

import com.alibaba.fastjson2.JSONObject;

import java.util.Map;

public interface GetCollectListService {
    JSONObject getCollectList(Map<String, String> data);
}
