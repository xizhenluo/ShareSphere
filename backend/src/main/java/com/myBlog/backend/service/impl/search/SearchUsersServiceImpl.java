package com.myBlog.backend.service.impl.search;

import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.myBlog.backend.mapper.UserMapper;
import com.myBlog.backend.pojo.User;
import com.myBlog.backend.service.search.SearchUsersService;
import com.mysql.cj.util.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class SearchUsersServiceImpl implements SearchUsersService {
    @Autowired
    UserMapper userMapper;

    @Override
    public List<JSONObject> searchUsers(Map<String, String> data) {
        String keyword = data.get("keyword");

        QueryWrapper<User> userWrapper = new QueryWrapper<>();
        userWrapper.like(!StringUtils.isNullOrEmpty(keyword),"username", keyword)
                .orderByAsc("username");

        List<User> users = userMapper.selectList(userWrapper);

        List<JSONObject> userInfoList = new ArrayList<>();
        for (User user : users) {
            JSONObject userInfo = new JSONObject();
            userInfo.put("id", user.getId());
            userInfo.put("username", user.getUsername());
            userInfo.put("photo", user.getPhoto());
            userInfo.put("identity", user.getIsAdmin() ? "admin" : "user");
            userInfo.put("email", user.getEmail());
            userInfoList.add(userInfo);
        }
        return userInfoList;
    }
}
