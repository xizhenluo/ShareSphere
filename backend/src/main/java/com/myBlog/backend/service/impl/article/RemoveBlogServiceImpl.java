package com.myBlog.backend.service.impl.article;

import com.myBlog.backend.mapper.ArticleMapper;
import com.myBlog.backend.pojo.Article;
import com.myBlog.backend.pojo.User;
import com.myBlog.backend.service.article.RemoveBlogService;
import com.myBlog.backend.service.impl.utils.UserDetailsImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class RemoveBlogServiceImpl implements RemoveBlogService {
    @Autowired
    private ArticleMapper articleMapper;

    @Override
    public Map<String, String> removeBlog(Map<String, String> data) {
        UsernamePasswordAuthenticationToken authenticationToken =
                (UsernamePasswordAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl loginUser = (UserDetailsImpl) authenticationToken.getPrincipal();
        User user = loginUser.getUser();

        Map<String, String> map = new HashMap<>();
        int articleId = Integer.parseInt(data.get("blog_id"));
        Article targetArticle = articleMapper.selectById(articleId);

        if (targetArticle == null) {
            map.put("error_message", "该博文不存在或已被删除");
            return map;
        }

        // 只有管理员或者作者能够删除帖子
        if (!user.getIsAdmin() && !targetArticle.getAuthorId().equals(user.getId())) {
            map.put("error_message", "没有作者权限或管理员权限");
            return map;
        }

        articleMapper.deleteById(articleId);
        map.put("error_message", "success");
        return map;
    }
}
