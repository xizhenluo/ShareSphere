package com.myBlog.backend.service.userlist;

import java.util.Map;

public interface AdminifyUserService {
    Map<String, String> adminifyUser(Map<String, String> data);
    Map<String, String> deadminifyUser(Map<String, String> data);
}
