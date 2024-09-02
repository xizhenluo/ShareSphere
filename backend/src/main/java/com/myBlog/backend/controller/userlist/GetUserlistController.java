package com.myBlog.backend.controller.userlist;

import com.myBlog.backend.pojo.User;
import com.myBlog.backend.service.userlist.GetUserlistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@CrossOrigin
public class GetUserlistController {
    @Autowired
    private GetUserlistService getUserlistService;

    @GetMapping("/userlist/get/")
    public List<User> getUserlist() {
        return getUserlistService.getUserlist();
    }
}
