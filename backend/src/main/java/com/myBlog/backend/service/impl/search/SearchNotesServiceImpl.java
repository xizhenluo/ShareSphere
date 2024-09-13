package com.myBlog.backend.service.impl.search;

import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.myBlog.backend.mapper.NoticeboardMapper;
import com.myBlog.backend.mapper.UserMapper;
import com.myBlog.backend.pojo.Noticeboard;
import com.myBlog.backend.service.search.SearchNotesService;
import com.mysql.cj.util.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class SearchNotesServiceImpl implements SearchNotesService {
    @Autowired
    NoticeboardMapper noticeboardMapper;

    @Autowired
    UserMapper userMapper;

    @Override
    public List<JSONObject> searchNotes(Map<String, String> data) {
        String keyword = data.get("keyword");
        QueryWrapper<Noticeboard> notesWrapper = new QueryWrapper<>();
        notesWrapper.or(query -> query.like(!StringUtils.isNullOrEmpty(keyword), "title", keyword))
                .or(query -> query.like(!StringUtils.isNullOrEmpty(keyword), "content", keyword))
                .orderByDesc("id");

        List<Noticeboard> notes = noticeboardMapper.selectList(notesWrapper);

        List<JSONObject> noteInfoList = new ArrayList<>();
        for (Noticeboard note : notes) {
            JSONObject noteInfo = new JSONObject();
            noteInfo.put("id", note.getId());
            noteInfo.put("title", note.getTitle());
            noteInfo.put("authorId", note.getAdminId());
            noteInfo.put("authorName", userMapper.selectById(note.getAdminId()).getUsername());
            noteInfo.put("authorPhoto", userMapper.selectById(note.getAdminId()).getPhoto());
            noteInfo.put("content", note.getContent());
            noteInfo.put("createTime", note.getCreateTime());
            noteInfoList.add(noteInfo);
        }

        return noteInfoList;
    }
}