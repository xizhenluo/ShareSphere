package com.myBlog.backend.service.impl.community.friendship;

import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.myBlog.backend.mapper.FriendshipMapper;
import com.myBlog.backend.mapper.UserMapper;
import com.myBlog.backend.pojo.Friendship;
import com.myBlog.backend.pojo.User;
import com.myBlog.backend.service.community.friendship.GetFriendshipListService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class GetFriendshipListServiceImpl implements GetFriendshipListService {
    @Autowired
    private FriendshipMapper friendshipMapper;

    @Autowired
    private UserMapper userMapper;

    // 获取关注列表
    @Override
    public JSONObject getFollowList(Map<String, String> data) {
        int userId = Integer.parseInt(data.get("user_id"));
        QueryWrapper<Friendship> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId).eq("status", false);
        List<Friendship> followList = friendshipMapper.selectList(queryWrapper);

        List<User> followers = new ArrayList<>();
        for (Friendship f : followList) {
            followers.add(userMapper.selectById(f.getFollowId()));
        }
        int numFollow = followers.size();

        JSONObject resp = new JSONObject();
        resp.put("followers", followers);
        resp.put("numFollow", numFollow);
        return resp;
    }

    // 获取粉丝列表
    @Override
    public JSONObject getFansList(Map<String, String> data) {
        int followId = Integer.parseInt(data.get("follow_id"));
        QueryWrapper<Friendship> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("follow_id", followId).eq("status", false);
        List<Friendship> fansList = friendshipMapper.selectList(queryWrapper);

        List<User> fans = new ArrayList<>();
        for (Friendship f : fansList) {
            fans.add(userMapper.selectById(f.getUserId()));
        }
        int numFan = fans.size();
        JSONObject resp = new JSONObject();
        resp.put("fans", fans);
        resp.put("numFan", numFan);
        return resp;
    }
}
