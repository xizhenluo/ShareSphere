package com.myBlog.backend.controller;

import com.myBlog.backend.service.search.SearchBlogsService;
import com.myBlog.backend.service.search.SearchNotesService;
import com.myBlog.backend.service.search.SearchUsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@CrossOrigin
public class SearchController {
    @Autowired
    SearchNotesService searchNotesService;

    @Autowired
    SearchBlogsService searchBlogsService;

    @Autowired
    SearchUsersService searchUsersService;

//    @GetMapping("/search/all/")

    @GetMapping("/search/notes/")
    public String searchNotes(@RequestParam Map<String, String> data) {
        return searchNotesService.searchNotes(data).toString();
    }

    @GetMapping("/search/blogs/")
    public String searchBlogs(@RequestParam Map<String, String> data) {
        return searchBlogsService.searchBlogs(data).toString();
    }

    @GetMapping("/search/users/")
    public String searchUsers(@RequestParam Map<String, String> data) {
        return searchUsersService.searchUsers(data).toString();
    }

}
