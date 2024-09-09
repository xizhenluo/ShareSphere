package com.myBlog.backend.controller;

import com.myBlog.backend.pojo.ChatMessage;
import com.myBlog.backend.service.community.chat.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin
public class ChatController {
    @Autowired
    ChatService chatService;

    @PostMapping("/chat/sendmessage/")
    public Map<String, String> sendMessage(@RequestParam Map<String, String> data) {
        return chatService.sendMessage(data);
    }

    @GetMapping("/chat/getlist/")
    public List<ChatMessage> getMessageList(@RequestParam Map<String, String> data) {
        return chatService.getMessageList(data);
    }
}
