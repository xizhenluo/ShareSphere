package com.myBlog.backend.controller.community.friendship;

import com.myBlog.backend.pojo.User;
import com.myBlog.backend.service.community.friendship.GetFriendshipListService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin
public class GetFriendshipListController {
    @Autowired
    private GetFriendshipListService getFriendshipListService;

    @GetMapping("/friendship/followers/")
    public List<User> getFollowers(@RequestParam Map<String, String> data) {
        return getFriendshipListService.getFollowList(data);
    }

    @GetMapping("/friendship/fans/")
    public List<User> getFans(@RequestParam Map<String, String> data) {
        return getFriendshipListService.getFansList(data);
    }
}
