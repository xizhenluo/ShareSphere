package com.myBlog.backend.service.impl.noticeboard;

import com.myBlog.backend.mapper.NoticeboardMapper;
import com.myBlog.backend.mapper.UserMapper;
import com.myBlog.backend.pojo.Noticeboard;
import com.myBlog.backend.pojo.User;
import com.myBlog.backend.service.noticeboard.InfoNoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class InfoNoticeServiceImpl implements InfoNoticeService {
    @Autowired
    NoticeboardMapper noticeboardMapper;
    @Autowired
    UserMapper userMapper;

    @Override
    public Map<String, String> getInfoNotice(Map<String, String> data) {
        System.out.println(data);
        int noticeId = Integer.parseInt(data.get("notice_id"));
        Noticeboard targetNotice = noticeboardMapper.selectById(noticeId);

        Map<String, String> map = new HashMap<>();
        if (targetNotice == null) {
            map.put("error_message", "访问的公告不存在或已被删除！");
            return map;
        }

        int adminId = targetNotice.getAdminId();

        User admin = userMapper.selectById(adminId);
        String adminName = admin.getUsername();
        String title = targetNotice.getTitle();
        String content = targetNotice.getContent();
        String createTime = targetNotice.getCreateTime().toString();

        map.put("title", title);
        map.put("content", content);
        map.put("admin_name", adminName);
        map.put("create_time", createTime);
        map.put("error_message", "success");

        return map;
    }
}
