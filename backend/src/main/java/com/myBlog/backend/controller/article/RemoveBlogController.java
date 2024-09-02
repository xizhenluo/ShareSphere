package com.myBlog.backend.controller.article;

import com.myBlog.backend.service.article.RemoveBlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@CrossOrigin
public class RemoveBlogController {
    @Autowired
    private RemoveBlogService removeBlogService;

    @PostMapping("/blog/remove/")
    public Map<String, String> removeBlog(@RequestParam Map<String, String> data) {
        return removeBlogService.removeBlog(data);
    }
}
