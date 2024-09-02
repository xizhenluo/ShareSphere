package com.myBlog.backend.service.article;

import com.myBlog.backend.pojo.Article;

import java.util.List;
import java.util.Map;

public interface GetListBlogService {
    List<Article> getListBlog(Map<String, String> data);
}
