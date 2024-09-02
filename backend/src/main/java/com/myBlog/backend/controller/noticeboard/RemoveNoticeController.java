package com.myBlog.backend.controller.noticeboard;

import com.myBlog.backend.service.noticeboard.RemoveNoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@CrossOrigin
public class RemoveNoticeController {
    @Autowired
    private RemoveNoticeService removeNoticeService;

    @PostMapping("/noticeboard/remove/")
    public Map<String, String> removeNotice(@RequestParam Map<String, String> data) {
        return removeNoticeService.removeNotice(data);
    }
}
