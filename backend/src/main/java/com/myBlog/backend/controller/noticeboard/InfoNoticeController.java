package com.myBlog.backend.controller.noticeboard;

import com.myBlog.backend.service.noticeboard.InfoNoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@CrossOrigin
public class InfoNoticeController {
    @Autowired
    private InfoNoticeService infoNoticeService;

    @GetMapping("/noticeboard/info/")
    public Map<String, String> getInfoNotice(@RequestParam Map<String, String> data) {
        return infoNoticeService.getInfoNotice(data);
    }
}
