package com.myBlog.backend.controller.tag;

import com.myBlog.backend.service.tag.AddTagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@CrossOrigin
public class AddTagController {
    @Autowired
    private AddTagService addTagService;

    @PostMapping("/tag/add/")
    public Map<String, String> addTag(@RequestParam Map<String, String> data) {
        return addTagService.addTag(data);
    }
}
