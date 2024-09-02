package com.myBlog.backend.controller.noticeboard;

import com.myBlog.backend.pojo.Noticeboard;
import com.myBlog.backend.service.noticeboard.GetListNoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@CrossOrigin
public class GetListNoticeController {
    @Autowired
    private GetListNoticeService getListNoticeService;

    @GetMapping("/noticeboard/getlist/")
    public List<Noticeboard> getListNotice() {
        return getListNoticeService.getListNotice();
    }
}
