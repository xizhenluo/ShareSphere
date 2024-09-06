package com.myBlog.backend.service.impl.article;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.myBlog.backend.mapper.CollectMapper;
import com.myBlog.backend.mapper.DislikesMapper;
import com.myBlog.backend.mapper.LikesMapper;
import com.myBlog.backend.pojo.Collect;
import com.myBlog.backend.pojo.Dislikes;
import com.myBlog.backend.pojo.Likes;
import com.myBlog.backend.pojo.User;
import com.myBlog.backend.service.article.InfoLikesService;
import com.myBlog.backend.service.impl.utils.UserDetailsImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class InfoLikesServiceImpl implements InfoLikesService {
    @Autowired
    LikesMapper likesMapper;
    @Autowired
    DislikesMapper dislikesMapper;
    @Autowired
    CollectMapper collectMapper;

    @Override
    public Map<String, String> infoLikes(Map<String, String> data) {
        UsernamePasswordAuthenticationToken authenticationToken =
                (UsernamePasswordAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl loginUser = (UserDetailsImpl) authenticationToken.getPrincipal();
        User user = loginUser.getUser();

        int articleId = Integer.parseInt(data.get("blog_id"));

        Map<String, String> map = new HashMap<>();
        QueryWrapper<Likes> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", user.getId()).eq("blog_id", articleId).eq("status", false);

        if (likesMapper.selectCount(queryWrapper) > 0) {
            map.put("has_liked", "true");
        } else {
            map.put("has_liked", "false");
        }
        map.put("error_message","success");
        return map;
    }

    @Override
    public Map<String, String> infoDislikes(Map<String, String> data) {
        UsernamePasswordAuthenticationToken authenticationToken =
                (UsernamePasswordAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl loginUser = (UserDetailsImpl) authenticationToken.getPrincipal();
        User user = loginUser.getUser();

        int articleId = Integer.parseInt(data.get("blog_id"));

        Map<String, String> map = new HashMap<>();
        QueryWrapper<Dislikes> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", user.getId()).eq("blog_id", articleId).eq("status", false);

        if (dislikesMapper.selectCount(queryWrapper) > 0) {
            map.put("has_disliked", "true");
        } else {
            map.put("has_disliked", "false");
        }
        map.put("error_message","success");
        return map;
    }

    @Override
    public Map<String, String> infoCollects(Map<String, String> data) {
        UsernamePasswordAuthenticationToken authenticationToken =
                (UsernamePasswordAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl loginUser = (UserDetailsImpl) authenticationToken.getPrincipal();
        User user = loginUser.getUser();

        int articleId = Integer.parseInt(data.get("blog_id"));

        Map<String, String> map = new HashMap<>();
        QueryWrapper<Collect> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", user.getId()).eq("blog_id", articleId).eq("status", false);

        if (collectMapper.selectCount(queryWrapper) > 0) {
            map.put("has_collected", "true");
        } else {
            map.put("has_collected", "false");
        }
        map.put("error_message","success");
        return map;
    }
}
