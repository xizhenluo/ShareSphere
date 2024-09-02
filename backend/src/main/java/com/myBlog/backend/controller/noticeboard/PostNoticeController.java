package com.myBlog.backend.controller.noticeboard;

import com.myBlog.backend.service.noticeboard.PostNoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@CrossOrigin
public class PostNoticeController {
    @Autowired
    private PostNoticeService postNoticeService;

    @PostMapping("/noticeboard/post/")
    public Map<String, String> postNotice(@RequestParam Map<String, String> data) {
        return postNoticeService.postNotice(data);
    }
}
