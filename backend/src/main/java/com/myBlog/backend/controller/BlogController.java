package com.myBlog.backend.controller;

import com.myBlog.backend.service.article.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@CrossOrigin
public class BlogController {
    @Autowired
    private GetListBlogService getListBlogService;

    @Autowired
    private PostBlogService postBlogService;

    @Autowired
    private ReadBlogService readBlogService;

    @Autowired
    private RemoveBlogService removeBlogService;

    @Autowired
    private UpdateBlogService updateBlogService;

    @GetMapping("/blog/getlist/")
    public String getListBlog(@RequestParam Map<String, String> data) {
        return getListBlogService.getListBlog(data).toJSONString();
    }

    @PostMapping("/blog/post/")
    public Map<String, String> postBlog(@RequestParam Map<String, String> data){
        return postBlogService.postBlog(data);
    }

    @GetMapping("/blog/info/")
    public Map<String,String> readBlog(@RequestParam Map<String, String> data) {
        return readBlogService.readBlog(data);
    }

    @PostMapping("/blog/remove/")
    public Map<String, String> removeBlog(@RequestParam Map<String, String> data) {
        return removeBlogService.removeBlog(data);
    }

    @PostMapping("/blog/update/")
    public Map<String, String> updateBlog(@RequestParam Map<String, String> data) {
        return updateBlogService.updateBlog(data);
    }

}
