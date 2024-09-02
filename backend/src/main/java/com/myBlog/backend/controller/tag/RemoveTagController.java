package com.myBlog.backend.controller.tag;

import com.myBlog.backend.service.tag.RemoveTagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@CrossOrigin
public class RemoveTagController {
    @Autowired
    private RemoveTagService removeTagService;

    @PostMapping("/tag/remove/")
    public Map<String, String> removeTag(@RequestParam Map<String, String> data) {
        return removeTagService.removeTag(data);
    }
}
