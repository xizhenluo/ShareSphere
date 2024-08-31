package com.myBlog.backend.service.impl.noticeboard;

import com.myBlog.backend.mapper.NoticeboardMapper;
import com.myBlog.backend.pojo.Noticeboard;
import com.myBlog.backend.pojo.User;
import com.myBlog.backend.service.impl.utils.UserDetailsImpl;
import com.myBlog.backend.service.noticeboard.RemoveNoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class RemoveNoticeServiceImpl implements RemoveNoticeService {
    @Autowired
    NoticeboardMapper noticeboardMapper;

    @Override
    public Map<String, String> removeNotice(Map<String, String> data) {
        UsernamePasswordAuthenticationToken authenticationToken =
                (UsernamePasswordAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl loginUser = (UserDetailsImpl) authenticationToken.getPrincipal();
        User user = loginUser.getUser();

        System.out.println(data);

        Map<String, String> map = new HashMap<>();
        if (!user.getIsAdmin()) {
            map.put("error_message", "只有管理员才能删除公告！");
            return map;
        }

        int targetId = Integer.parseInt(data.get("notice_id"));
        Noticeboard targetNoticeboard = noticeboardMapper.selectById(targetId);

        if (targetNoticeboard == null) {
            map.put("error_message", "该公告不存在或已删除");
            return map;
        }
        noticeboardMapper.deleteById(targetId);
        map.put("error_message", "success");
        return map;
    }
}
