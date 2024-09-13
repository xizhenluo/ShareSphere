package com.myBlog.backend.service.impl.search;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.myBlog.backend.mapper.ArticleMapper;
import com.myBlog.backend.mapper.TagMapper;
import com.myBlog.backend.mapper.UserMapper;
import com.myBlog.backend.pojo.Article;
import com.myBlog.backend.service.search.SearchBlogsService;
import com.mysql.cj.util.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class SearchBlogsServiceImpl implements SearchBlogsService {
    @Autowired
    ArticleMapper articleMapper;

    @Autowired
    UserMapper userMapper;

    @Autowired
    TagMapper tagMapper;

    @Override
    public List<JSONObject> searchBlogs(Map<String, String> data) {
        String keyword = data.get("keyword");

        QueryWrapper<Article> blogWrapper = new QueryWrapper<>();
        blogWrapper.or(query -> query.like(!StringUtils.isNullOrEmpty(keyword), "title", keyword))
                .or(query -> query.like(!StringUtils.isNullOrEmpty(keyword), "content", keyword));
        blogWrapper.orderByAsc("id");
        List<Article> blogs = articleMapper.selectList(blogWrapper);

        List<JSONObject> blogInfoList = new ArrayList<>();
        for (Article article : blogs) {
            JSONObject blogInfo = new JSONObject();
            blogInfo.put("id", article.getId());
            blogInfo.put("title", article.getTitle());
            blogInfo.put("tagName", tagMapper.selectById(article.getTag()).getTitle());
            blogInfo.put("authorId", article.getAuthorId());
            blogInfo.put("authorName", userMapper.selectById(article.getAuthorId()).getUsername());
            blogInfo.put("authorPhoto", userMapper.selectById(article.getAuthorId()).getPhoto());
            blogInfo.put("content", article.getContent());
            blogInfo.put("createTime", article.getCreateTime());
            blogInfo.put("updateTime", article.getUpdateTime());
            blogInfo.put("numLikes", article.getLikes());
            blogInfo.put("numDislikes", article.getDislikes());
            blogInfo.put("numCollects", article.getCollects());
            blogInfo.put("numSeens", article.getSeens());
            blogInfoList.add(blogInfo);
        }

        return blogInfoList;
    }
}
