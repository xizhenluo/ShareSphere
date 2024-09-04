package com.myBlog.backend.controller;

import com.myBlog.backend.pojo.User;
import com.myBlog.backend.service.userlist.AdminifyUserService;
import com.myBlog.backend.service.userlist.GetUserlistService;
import com.myBlog.backend.service.userlist.RemoveUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin
public class UserManagementController {
    @Autowired
    private GetUserlistService getUserlistService;

    @Autowired
    private AdminifyUserService adminifyUserService;

    @Autowired
    private RemoveUserService removeUserService;

    @GetMapping("/userlist/get/")
    public List<User> getUserlist() {
        return getUserlistService.getUserlist();
    }

    @PostMapping("/userlist/adminify/")
    public Map<String, String> adminifyUser(@RequestParam Map<String, String> data) {
        return adminifyUserService.adminifyUser(data);
    }

    @PostMapping("/userlist/deadminify/")
    public Map<String, String> deadminifyUser(@RequestParam Map<String, String> data) {
        return adminifyUserService.deadminifyUser(data);
    }

    @PostMapping("/userlist/remove/")
    public Map<String,String> removeUser(@RequestParam Map<String,String> data){
        return removeUserService.removeUser(data);
    }
}
