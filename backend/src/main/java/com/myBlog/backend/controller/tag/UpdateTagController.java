package com.myBlog.backend.controller.tag;

import com.myBlog.backend.service.tag.UpdateTagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@CrossOrigin
public class UpdateTagController {
    @Autowired
    private UpdateTagService updateTagService;

    @PostMapping("/tag/update/")
    public Map<String,String> updateTag(@RequestParam Map<String,String> data){
        return updateTagService.updateTag(data);
    }
}
