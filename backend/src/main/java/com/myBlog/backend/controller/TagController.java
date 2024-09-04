package com.myBlog.backend.controller;

import com.myBlog.backend.pojo.Tag;
import com.myBlog.backend.service.tag.AddTagService;
import com.myBlog.backend.service.tag.GetListTagService;
import com.myBlog.backend.service.tag.RemoveTagService;
import com.myBlog.backend.service.tag.UpdateTagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin
public class TagController {
    @Autowired
    private AddTagService addTagService;

    @Autowired
    private GetListTagService getListTagService;

    @Autowired
    private RemoveTagService removeTagService;

    @Autowired
    private UpdateTagService updateTagService;

    @PostMapping("/tag/add/")
    public Map<String, String> addTag(@RequestParam Map<String, String> data) {
        return addTagService.addTag(data);
    }

    @GetMapping("/tag/getlist/")
    public List<Tag> getListTag() {
        return getListTagService.getListTag();
    }

    @PostMapping("/tag/remove/")
    public Map<String, String> removeTag(@RequestParam Map<String, String> data) {
        return removeTagService.removeTag(data);
    }

    @PostMapping("/tag/update/")
    public Map<String,String> updateTag(@RequestParam Map<String,String> data){
        return updateTagService.updateTag(data);
    }
}
