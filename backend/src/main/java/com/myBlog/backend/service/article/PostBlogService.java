package com.myBlog.backend.service.article;

import java.util.Map;

public interface PostBlogService {
    Map<String, String> postBlog(Map<String, String> data);
}
