package com.myBlog.backend.service.community.friendship;

import com.myBlog.backend.pojo.User;

import java.util.List;
import java.util.Map;

public interface GetFriendshipListService {
    List<User> getFollowList(Map<String, String> data);
    List<User> getFansList(Map<String, String> data);
}
