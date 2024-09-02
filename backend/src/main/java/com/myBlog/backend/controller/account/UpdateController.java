package com.myBlog.backend.controller.account;

import com.myBlog.backend.service.account.UpdateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@CrossOrigin
public class UpdateController {

    @Autowired
    private UpdateService updateService;

    @PostMapping("/account/update/")
    public Map<String, String> updateInfo(@RequestParam Map<String, String> data) {
        return updateService.updateInfo(data);
    }

    @PostMapping("account/updatepassword/")
    public Map<String, String> updatePassword(@RequestParam Map<String, String> data) {
        return updateService.updatePassword(data);
    }
}
