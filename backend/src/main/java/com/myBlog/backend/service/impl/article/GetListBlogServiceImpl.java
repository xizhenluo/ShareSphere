package com.myBlog.backend.service.impl.article;

import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.myBlog.backend.mapper.ArticleMapper;
import com.myBlog.backend.pojo.Article;
import com.myBlog.backend.service.article.GetListBlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class GetListBlogServiceImpl implements GetListBlogService {

    @Autowired
    private ArticleMapper articleMapper;

    @Override
    public JSONObject getListBlog(Map<String, String> data) {
        QueryWrapper<Article> queryWrapper = new QueryWrapper<>();

        if (data.get("author_id") != null) {
            queryWrapper.eq("author_id", data.get("author_id"));
        }
        List<Article> blogs = articleMapper.selectList(queryWrapper);
        JSONObject resp = new JSONObject();
        resp.put("numBlog", blogs.size());

        if (data.get("tag") != null) {
            // 之后要改成多选，即tag为字符串，需要解析成链表后用queryWrapper的in方法进行集合查找
            queryWrapper.eq("tag", data.get("tag"));
        }
        queryWrapper.orderByDesc("update_time"); //按照修改时间排序

        List<Article> filtedBlogs = articleMapper.selectList(queryWrapper);
        resp.put("blogs", filtedBlogs);

        return resp;
    }
}
