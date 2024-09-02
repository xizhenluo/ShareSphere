package com.myBlog.backend.controller.tag;

import com.myBlog.backend.pojo.Tag;
import com.myBlog.backend.service.tag.GetListTagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@CrossOrigin
public class GetListTagController {

    @Autowired
    private GetListTagService getListTagService;

    @GetMapping("/tag/getlist/")
    public List<Tag> getListTag() {
        return getListTagService.getListTag();
    }
}
