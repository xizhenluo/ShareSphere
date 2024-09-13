package com.myBlog.backend.service.search;

import com.alibaba.fastjson2.JSONObject;

import java.util.List;
import java.util.Map;

public interface SearchNotesService {
    List<JSONObject> searchNotes(Map<String, String> data);
}
