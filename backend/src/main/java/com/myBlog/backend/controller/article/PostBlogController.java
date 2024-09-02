package com.myBlog.backend.controller.article;

import com.myBlog.backend.service.article.PostBlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@CrossOrigin
public class PostBlogController {
    @Autowired
    private PostBlogService postBlogService;

    @PostMapping("/blog/post/")
    public Map<String, String> postBlog(@RequestParam Map<String, String> data){
        return postBlogService.postBlog(data);
    }
}
