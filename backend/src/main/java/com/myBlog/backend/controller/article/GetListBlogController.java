package com.myBlog.backend.controller.article;

import com.myBlog.backend.pojo.Article;
import com.myBlog.backend.service.article.GetListBlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin
public class GetListBlogController {
    @Autowired
    private GetListBlogService getListBlogService;

    @GetMapping("/blog/getlist/")
    public List<Article> getListBlog(@RequestParam Map<String, String> data) {
        return getListBlogService.getListBlog(data);
    }
}
