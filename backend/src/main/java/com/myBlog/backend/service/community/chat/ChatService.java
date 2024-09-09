package com.myBlog.backend.service.community.chat;

import com.myBlog.backend.pojo.ChatMessage;

import java.util.List;
import java.util.Map;

public interface ChatService {
    Map<String, String> sendMessage(Map<String, String> data);
    List<ChatMessage> getMessageList(Map<String, String> data);
}
