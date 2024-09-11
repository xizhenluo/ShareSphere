package com.myBlog.backend.service.community.chat;

import com.alibaba.fastjson2.JSONObject;
import com.myBlog.backend.pojo.ChatMessage;
import com.myBlog.backend.pojo.User;

import java.util.List;
import java.util.Map;

public interface ChatService {
    Map<String, String> sendMessage(Map<String, String> data);
    List<ChatMessage> getMessageList(Map<String, String> data);
    Map<String, String> readMessage(Map<String, String> data);
    JSONObject getUnreadSenderList();
}
