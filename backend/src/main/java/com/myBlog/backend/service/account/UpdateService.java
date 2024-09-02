package com.myBlog.backend.service.account;

import java.util.Map;

public interface UpdateService {

    // 用户修改个人信息：参数为修改数据
    Map<String, String> updateInfo(Map<String, String> data);
    Map<String, String> updatePassword(Map<String, String> data);
}
