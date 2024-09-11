package com.myBlog.backend.service.article;

import java.util.Map;

public interface ReadBlogService {
    Map<String, String> readBlog(Map<String, String> data);
    Map<String, String> infoBlog(Map<String, String> data);
}
