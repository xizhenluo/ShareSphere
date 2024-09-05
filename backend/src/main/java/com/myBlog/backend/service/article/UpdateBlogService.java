package com.myBlog.backend.service.article;

import java.util.Map;

public interface UpdateBlogService {
    Map<String, String> updateBlog(Map<String, String> data);
    Map<String, String> likeBlog(Map<String, String> data);
    Map<String, String> dislikeBlog(Map<String, String> data);
    Map<String, String> undoLikeBlog(Map<String, String> data);
    Map<String, String> undoDislikeBlog(Map<String, String> data);
}
