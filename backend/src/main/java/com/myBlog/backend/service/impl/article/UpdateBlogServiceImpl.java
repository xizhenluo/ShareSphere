package com.myBlog.backend.service.impl.article;

import com.myBlog.backend.mapper.ArticleMapper;
import com.myBlog.backend.pojo.Article;
import com.myBlog.backend.pojo.User;
import com.myBlog.backend.service.article.UpdateBlogService;
import com.myBlog.backend.service.impl.utils.UserDetailsImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class UpdateBlogServiceImpl implements UpdateBlogService {
    @Autowired
    private ArticleMapper articleMapper;

    @Override
    public Map<String, String> updateBlog(Map<String, String> data) {
        UsernamePasswordAuthenticationToken authenticationToken =
                (UsernamePasswordAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl loginUser = (UserDetailsImpl) authenticationToken.getPrincipal();
        User user = loginUser.getUser();

        Map<String, String> map = new HashMap<>();

        int articleId = Integer.parseInt(data.get("blog_id"));
        Article targetArticle = articleMapper.selectById(articleId);
        if (targetArticle == null) {
            map.put("error_message", "目标博文不存在或已被删除");
            return map;
        }

        if (!Objects.equals(user.getId(), targetArticle.getAuthorId())) {
            map.put("error_message", "没有作者权限");
            return map;
        }

        String title = data.get("title");
        String content = data.get("content");
        String tag = data.get("tag");

        if (title == null || title.isEmpty()) {
            map.put("error_message", "标题不能为空");
            return map;
        }
        if (title.length() > 50) {
            map.put("error_message", "标题长度不能超过50字符");
            return map;
        }
        if (content == null || content.isEmpty()) {
            map.put("error_message", "正文不能为空");
            return map;
        }
        if (content.length() > 10000) {
            map.put("error_message", "正文长度不能超过10000字符");
            return map;
        }
        if (tag != null && tag.length() > 5) {
            map.put("error_message", "标签数目不能超过5个");
            return map;
        }
        if ("".equals(tag)) {
            map.put("error_message", "请选择标签");
            return map;
        }

        Article article = new Article(
                targetArticle.getId(),
                title,
                tag,
                targetArticle.getAuthorId(),
                content,
                targetArticle.getCreateTime(),
                new Date()
        );
        articleMapper.updateById(article);
        map.put("error_message", "success");
        return map;
    }
}
