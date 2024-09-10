package com.myBlog.backend.controller;

import com.myBlog.backend.service.account.InfoService;
import com.myBlog.backend.service.account.LoginService;
import com.myBlog.backend.service.account.RegisterService;
import com.myBlog.backend.service.account.UpdateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@CrossOrigin
public class AccountController {

    @Autowired
    private InfoService infoService;

    @Autowired
    private LoginService loginService;

    @Autowired
    private RegisterService registerService;

    @Autowired
    private UpdateService updateService;

    @GetMapping("/account/info/")
    public Map<String, String> getInfo() {
        return infoService.getInfo();
    }

    @PostMapping("/account/token/")
    public Map<String, String> getToken(@RequestParam Map<String, String> map) {
        String username = map.get("username");
        String password = map.get("password");
        return loginService.getToken(username, password);
    }

    @PostMapping("/account/register/")
    public Map<String, String> register(@RequestParam Map<String, String> map) {
        String username = map.get("username");
        String password = map.get("password");
        String confirmPassword = map.get("confirmPassword");
        String email = map.get("email");
        return registerService.register(username, password, confirmPassword, email);
    }

    @PostMapping("/account/update/")
    public Map<String, String> updateInfo(@RequestParam Map<String, String> data) {
        return updateService.updateInfo(data);
    }

    @PostMapping("/account/updatepassword/")
    public Map<String, String> updatePassword(@RequestParam Map<String, String> data) {
        return updateService.updatePassword(data);
    }
}
