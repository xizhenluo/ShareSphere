package com.myBlog.backend.service.community.friendship;

import java.util.Map;

public interface UpdateFriendshipService {
    Map<String, String> followFriendship(Map<String, String> data);
    Map<String, String> unfollowFriendship(Map<String, String> data);
}
