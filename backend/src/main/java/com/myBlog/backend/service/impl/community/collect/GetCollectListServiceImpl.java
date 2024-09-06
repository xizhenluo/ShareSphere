package com.myBlog.backend.service.impl.community.collect;

import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.myBlog.backend.mapper.ArticleMapper;
import com.myBlog.backend.mapper.CollectMapper;
import com.myBlog.backend.pojo.Article;
import com.myBlog.backend.pojo.Collect;
import com.myBlog.backend.service.community.collect.GetCollectListService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class GetCollectListServiceImpl implements GetCollectListService {
    @Autowired
    CollectMapper collectMapper;
    @Autowired
    ArticleMapper articleMapper;

    @Override
    public JSONObject getCollectList(Map<String, String> data) {

        int userId = Integer.parseInt(data.get("user_id"));
        QueryWrapper<Collect> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId).eq("status", false);
        List<Collect> collects = collectMapper.selectList(queryWrapper);

        List<Article> collectBlogs = new ArrayList<>();
        for (Collect collect : collects) {
            collectBlogs.add(articleMapper.selectById(collect.getBlogId()));
        }
        int numCollects = collectBlogs.size();

        JSONObject resp = new JSONObject();
        resp.put("numCollects", numCollects);
        resp.put("collects", collectBlogs);

        return resp;
    }
}
