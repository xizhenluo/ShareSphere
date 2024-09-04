package com.myBlog.backend.controller;

import com.myBlog.backend.pojo.Noticeboard;
import com.myBlog.backend.service.noticeboard.GetListNoticeService;
import com.myBlog.backend.service.noticeboard.InfoNoticeService;
import com.myBlog.backend.service.noticeboard.PostNoticeService;
import com.myBlog.backend.service.noticeboard.RemoveNoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin
public class NoticeboardController {
    @Autowired
    private GetListNoticeService getListNoticeService;

    @Autowired
    private InfoNoticeService infoNoticeService;

    @Autowired
    private PostNoticeService postNoticeService;

    @Autowired
    private RemoveNoticeService removeNoticeService;

    @GetMapping("/noticeboard/getlist/")
    public List<Noticeboard> getListNotice() {
        return getListNoticeService.getListNotice();
    }

    @GetMapping("/noticeboard/info/")
    public Map<String, String> getInfoNotice(@RequestParam Map<String, String> data) {
        return infoNoticeService.getInfoNotice(data);
    }

    @PostMapping("/noticeboard/post/")
    public Map<String, String> postNotice(@RequestParam Map<String, String> data) {
        return postNoticeService.postNotice(data);
    }

    @PostMapping("/noticeboard/remove/")
    public Map<String, String> removeNotice(@RequestParam Map<String, String> data) {
        return removeNoticeService.removeNotice(data);
    }
}
