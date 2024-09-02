package com.myBlog.backend.controller.userlist;

import com.myBlog.backend.service.userlist.RemoveUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@CrossOrigin
public class RemoveUserController {
    @Autowired
    private RemoveUserService removeUserService;

    @PostMapping("/userlist/remove/")
    public Map<String,String> removeUser(@RequestParam Map<String,String> data){
        return removeUserService.removeUser(data);
    }
}
