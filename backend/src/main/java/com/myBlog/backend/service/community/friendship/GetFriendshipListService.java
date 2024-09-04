package com.myBlog.backend.service.community.friendship;

import com.alibaba.fastjson2.JSONObject;

import java.util.Map;

public interface GetFriendshipListService {
    JSONObject getFollowList(Map<String, String> data);
    JSONObject getFansList(Map<String, String> data);
}
