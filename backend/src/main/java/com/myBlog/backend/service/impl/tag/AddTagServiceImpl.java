package com.myBlog.backend.service.impl.tag;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.myBlog.backend.mapper.TagMapper;
import com.myBlog.backend.pojo.Tag;
import com.myBlog.backend.pojo.User;
import com.myBlog.backend.service.impl.utils.UserDetailsImpl;
import com.myBlog.backend.service.tag.AddTagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class AddTagServiceImpl implements AddTagService {
    @Autowired
    private TagMapper tagMapper;

    @Override
    public Map<String, String> addTag(Map<String, String> data) {
        UsernamePasswordAuthenticationToken authenticationToken =
                (UsernamePasswordAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl loginUser = (UserDetailsImpl) authenticationToken.getPrincipal();
        User user = loginUser.getUser();

        Map<String, String> map = new HashMap<>();

        if (!user.getIsAdmin()) {
            map.put("error_message", "需要管理员权限");
            return map;
        }

        String title = data.get("title");
        String description = data.get("description");

        if (title == null || title.isEmpty()) {
            map.put("error_message", "标签名不能为空");
            return map;
        }
        if (title.length() > 50) {
            map.put("error_message", "标签名长度不能超过50字符");
            return map;
        }

        QueryWrapper<Tag> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("title", title);
        Tag sameTag = tagMapper.selectOne(queryWrapper);
        if (sameTag != null) {
            map.put("error_message", "已经存在相同名称的标签！");
            return map;
        }

        if (description == null || description.isEmpty()) {
            map.put("error_message", "标签描述不能为空");
            return map;
        }
        if (description.length() > 500) {
            map.put("error_message", "标签描述不能超过500个字符");
            return map;
        }

        Tag tag = new Tag(
                null,
                title,
                description
        );
        tagMapper.insert(tag);
        map.put("error_message", "success");
        return map;
    }
}
