package com.myBlog.backend.controller;

import com.myBlog.backend.service.article.InfoLikesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@CrossOrigin
public class LikeInfoController {
    @Autowired
    InfoLikesService likesService;

    @GetMapping("/blog/like/check/")
    public Map<String, String> infoLikes(@RequestParam Map<String, String> data) {
        return likesService.infoLikes(data);
    }

    @GetMapping("/blog/dislike/check/")
    public Map<String, String> infoDislikes(@RequestParam Map<String, String> data) {
        return likesService.infoDislikes(data);
    }

    @GetMapping("/blog/collect/check/")
    public Map<String, String> infoCollects(@RequestParam Map<String, String> data) {
        return likesService.infoCollects(data);
    }
}
