package com.myBlog.backend.controller.article;

import com.myBlog.backend.service.article.ReadBlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@CrossOrigin
public class ReadBlogController {
    @Autowired
    private ReadBlogService readBlogService;

    @GetMapping("/blog/info/")
    public Map<String,String> readBlog(@RequestParam Map<String, String> data) {
        return readBlogService.readBlog(data);
    }
}
