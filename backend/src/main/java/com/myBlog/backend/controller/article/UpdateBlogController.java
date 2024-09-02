package com.myBlog.backend.controller.article;

import com.myBlog.backend.service.article.UpdateBlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@CrossOrigin
public class UpdateBlogController {
    @Autowired
    private UpdateBlogService updateBlogService;

    @PostMapping("/blog/update/")
    public Map<String, String> updateBlog(@RequestParam Map<String, String> data) {
        return updateBlogService.updateBlog(data);
    }
}
