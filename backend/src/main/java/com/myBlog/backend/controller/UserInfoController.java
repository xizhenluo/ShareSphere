package com.myBlog.backend.controller;

import com.myBlog.backend.service.community.user.UserInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@CrossOrigin
public class UserInfoController {

    @Autowired
    private UserInfoService userInfoService;

    @GetMapping("/user/info/")
    public Map<String, String> getUserInfo(@RequestParam Map<String, String> data) {
        return userInfoService.getUserInfo(data);
    }

    @GetMapping("/friendship/follow/check/")
    public Map<String,String> checkFriendship(@RequestParam Map<String,String> data){
        return userInfoService.getHasFollow(data);
    }
}
