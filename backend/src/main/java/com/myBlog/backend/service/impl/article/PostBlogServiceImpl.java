package com.myBlog.backend.service.impl.article;

import com.myBlog.backend.mapper.ArticleMapper;
import com.myBlog.backend.pojo.Article;
import com.myBlog.backend.pojo.User;
import com.myBlog.backend.service.article.PostBlogService;
import com.myBlog.backend.service.impl.utils.UserDetailsImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class PostBlogServiceImpl implements PostBlogService {
    @Autowired
    private ArticleMapper articleMapper;

    @Override
    public Map<String, String> postBlog(Map<String, String> data) {
        UsernamePasswordAuthenticationToken authenticationToken =
                (UsernamePasswordAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl loginUser = (UserDetailsImpl) authenticationToken.getPrincipal();
        User user = loginUser.getUser();

        Map<String, String> map = new HashMap<>();

        String title = data.get("title");
        String tag = data.get("tag");
        String content = data.get("content");

        if (title == null || title.isEmpty()) {
            map.put("error_message", "标题不能为空");
            return map;
        }
        if (title.length() > 50) {
            map.put("error_message", "标题长度不能超过50字符");
            return map;
        }

        if (tag != null && tag.length() > 5) {
            map.put("error_message", "标签个数不能超过5个");
            return map;
        }
        if ("".equals(tag)) {
            map.put("error_message", "请选择标签");
            return map;
        }

        if (content == null || content.isEmpty()) {
            map.put("error_message", "文章内容不能为空");
            return map;
        }
        if (content.length() > 10000) {
            map.put("error_message", "文章内容不能超出10000字符");
            return map;
        }

        Article article = new Article(
                null,
                title,
                tag,
                user.getId(),
                content,
                new Date(),
                new Date(),
                null,
                null,
                null,
                null
        );
        articleMapper.insert(article);
        map.put("error_message", "success");
        return map;
    }
}
