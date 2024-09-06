package com.myBlog.backend.service.article;

import java.util.Map;

public interface InfoLikesService {
    Map<String, String> infoLikes(Map<String, String> data);
    Map<String, String> infoDislikes(Map<String, String> data);
    Map<String, String> infoCollects(Map<String, String> data);
}