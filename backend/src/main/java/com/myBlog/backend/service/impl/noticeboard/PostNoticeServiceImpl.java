package com.myBlog.backend.service.impl.noticeboard;

import com.myBlog.backend.mapper.NoticeboardMapper;
import com.myBlog.backend.pojo.Noticeboard;
import com.myBlog.backend.pojo.User;
import com.myBlog.backend.service.impl.utils.UserDetailsImpl;
import com.myBlog.backend.service.noticeboard.PostNoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class PostNoticeServiceImpl implements PostNoticeService {
    @Autowired
    private NoticeboardMapper noticeboardMapper;

    @Override
    public Map<String, String> postNotice(Map<String, String> data) {
        UsernamePasswordAuthenticationToken authenticationToken =
                (UsernamePasswordAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl loginUser = (UserDetailsImpl) authenticationToken.getPrincipal();
        User user = loginUser.getUser();

        Map<String, String> map = new HashMap<>();

        if (!user.getIsAdmin()) {
            map.put("error_message", "只有管理员才有权限发布公告！");
            return map;
        }

        int adminId = user.getId();
        String title = data.get("title");
        String content = data.get("content");

        if (title == null || title.isEmpty()) {
            map.put("error_message", "标题不能为空");
            return map;
        }
        if (title.length() > 50) {
            map.put("error_message", "标题长度不能超过50字符");
            return map;
        }
        if (content == null || content.isEmpty()) {
            map.put("error_message", "公告内容不能为空");
            return map;
        }
        if (content.length() > 1000) {
            map.put("error_message", "标题长度不能超过1000字符");
            return map;
        }

        Noticeboard noticeboard = new Noticeboard(
                null,
                adminId,
                title,
                content,
                new Date()
        );
        noticeboardMapper.insert(noticeboard);
        map.put("error_message", "success");
        return map;
    }
}
