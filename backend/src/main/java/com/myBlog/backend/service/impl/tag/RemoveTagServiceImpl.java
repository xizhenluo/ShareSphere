package com.myBlog.backend.service.impl.tag;

import com.myBlog.backend.mapper.TagMapper;
import com.myBlog.backend.pojo.Tag;
import com.myBlog.backend.pojo.User;
import com.myBlog.backend.service.impl.utils.UserDetailsImpl;
import com.myBlog.backend.service.tag.RemoveTagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class RemoveTagServiceImpl implements RemoveTagService {
    @Autowired
    TagMapper tagMapper;

    @Override
    public Map<String, String> removeTag(Map<String, String> data) {

        UsernamePasswordAuthenticationToken authenticationToken =
                (UsernamePasswordAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl loginUser = (UserDetailsImpl) authenticationToken.getPrincipal();
        User user = loginUser.getUser();

        Map<String, String> map = new HashMap<>();
        if (!user.getIsAdmin()) {
            map.put("error_message", "没有管理员权限");
            return map;
        }

        int targetId = Integer.parseInt(data.get("tag_id"));
        Tag targetTag = tagMapper.selectById(targetId);

        if (targetTag == null) {
            map.put("error_message", "目标标签不存在或已删除");
            return map;
        }

        tagMapper.deleteById(targetId);
        map.put("error_message", "success");
        return map;
    }
}
