package com.myBlog.backend.controller;

import com.alibaba.fastjson2.JSONObject;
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
    public Map<String, String> readBlog(@RequestParam Map<String, String> data) {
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

    @PostMapping("/blog/like/")
    public Map<String, String> likeBlog(@RequestParam Map<String, String> data) {
        return updateBlogService.likeBlog(data);
    }

    @PostMapping("/blog/dislike/")
    public Map<String, String> dislikeBlog(@RequestParam Map<String, String> data) {
        return updateBlogService.dislikeBlog(data);
    }

    @PostMapping("/blog/undolike/")
    public Map<String, String> undoLikeBlog(@RequestParam Map<String, String> data) {
        return updateBlogService.undoLikeBlog(data);
    }

    @PostMapping("/blog/undodislike/")
    public Map<String, String> undoDislikeBlog(@RequestParam Map<String, String> data) {
        return updateBlogService.undoDislikeBlog(data);
    }

}
