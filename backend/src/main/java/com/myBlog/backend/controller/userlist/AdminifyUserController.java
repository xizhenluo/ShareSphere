package com.myBlog.backend.controller.userlist;

import com.myBlog.backend.service.userlist.AdminifyUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@CrossOrigin
public class AdminifyUserController {
    @Autowired
    private AdminifyUserService adminifyUserService;

    @PostMapping("/userlist/adminify/")
    public Map<String, String> adminifyUser(@RequestParam Map<String, String> data) {
        return adminifyUserService.adminifyUser(data);
    }

    @PostMapping("/userlist/deadminify/")
    public Map<String, String> deadminifyUser(@RequestParam Map<String, String> data) {
        return adminifyUserService.deadminifyUser(data);
    }
}
