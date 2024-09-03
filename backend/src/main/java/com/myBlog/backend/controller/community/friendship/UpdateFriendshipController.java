package com.myBlog.backend.controller.community.friendship;

import com.myBlog.backend.service.community.friendship.UpdateFriendshipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@CrossOrigin
public class UpdateFriendshipController {
    @Autowired
    private UpdateFriendshipService updateFriendshipService;

    @PostMapping("/friendship/follow/")
    public Map<String,String> followFriendship(@RequestParam Map<String,String> data){
        return updateFriendshipService.followFriendship(data);
    }

    @PostMapping("/friendship/unfollow/")
    public Map<String,String> unfollowFriendship(@RequestParam Map<String,String> data){
        return updateFriendshipService.unfollowFriendship(data);
    }
}
