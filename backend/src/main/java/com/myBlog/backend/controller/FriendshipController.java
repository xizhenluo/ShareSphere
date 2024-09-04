package com.myBlog.backend.controller;

import com.myBlog.backend.service.community.friendship.GetFriendshipListService;
import com.myBlog.backend.service.community.friendship.UpdateFriendshipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@CrossOrigin
public class FriendshipController {
    @Autowired
    private GetFriendshipListService getFriendshipListService;

    @Autowired
    private UpdateFriendshipService updateFriendshipService;

    @GetMapping("/friendship/followers/")
    public String getFollowers(@RequestParam Map<String, String> data) {
        return getFriendshipListService.getFollowList(data).toJSONString();
    }

    @GetMapping("/friendship/fans/")
    public String getFans(@RequestParam Map<String, String> data) {
        return getFriendshipListService.getFansList(data).toJSONString();
    }

    @PostMapping("/friendship/follow/")
    public Map<String,String> followFriendship(@RequestParam Map<String,String> data){
        return updateFriendshipService.followFriendship(data);
    }

    @PostMapping("/friendship/unfollow/")
    public Map<String,String> unfollowFriendship(@RequestParam Map<String,String> data){
        return updateFriendshipService.unfollowFriendship(data);
    }
}
