package com.myBlog.backend.service.impl.article;

import com.myBlog.backend.mapper.ArticleMapper;
import com.myBlog.backend.mapper.TagMapper;
import com.myBlog.backend.mapper.UserMapper;
import com.myBlog.backend.pojo.Article;
import com.myBlog.backend.service.article.ReadBlogService;
import com.myBlog.backend.service.article.UpdateBlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class ReadBlogServiceImpl implements ReadBlogService {
    @Autowired
    private ArticleMapper articleMapper;
    @Autowired
    private TagMapper tagMapper;
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private UpdateBlogService updateBlogService;

    @Override
    public Map<String, String> readBlog(Map<String, String> data) {

        updateBlogService.seeBlog(data);

        int articleId = Integer.parseInt(data.get("blog_id"));
        Article targetArticle = articleMapper.selectById(articleId);

        Map<String, String> resp = new HashMap<>();

        if (targetArticle == null) {
            resp.put("error_message", "访问的博文不存在或已被删除");
            return resp;
        }

        String title = targetArticle.getTitle();
        String content = targetArticle.getContent();
        int tag = Integer.parseInt(targetArticle.getTag());
        String tagName = tagMapper.selectById(tag).getTitle();
        String authorId = targetArticle.getAuthorId().toString();
        String authorName = userMapper.selectById(targetArticle.getAuthorId()).getUsername();
        String createTime = targetArticle.getCreateTime().toString();
        String updateTime = targetArticle.getUpdateTime().toString();
        String likes = targetArticle.getLikes().toString();
        String dislikes = targetArticle.getDislikes().toString();
        String collects = targetArticle.getCollects().toString();
        String seens = targetArticle.getSeens().toString();


        resp.put("author_id", authorId);
        resp.put("title", title);
        resp.put("content", content);
        resp.put("tag_name", tagName);
        resp.put("author_name", authorName);
        resp.put("create_time", createTime);
        resp.put("update_time", updateTime);
        resp.put("likes", likes);
        resp.put("dislikes", dislikes);
        resp.put("collects", collects);
        resp.put("seens", seens);
        resp.put("error_message", "success");

        return resp;
    }

    @Override
    public Map<String, String> infoBlog(Map<String, String> data) {

        int articleId = Integer.parseInt(data.get("blog_id"));
        Article targetArticle = articleMapper.selectById(articleId);

        Map<String, String> resp = new HashMap<>();

        if (targetArticle == null) {
            resp.put("error_message", "访问的博文不存在或已被删除");
            return resp;
        }

        String title = targetArticle.getTitle();
        String content = targetArticle.getContent();
        int tag = Integer.parseInt(targetArticle.getTag());
        String tagName = tagMapper.selectById(tag).getTitle();
        String authorId = targetArticle.getAuthorId().toString();
        String authorName = userMapper.selectById(targetArticle.getAuthorId()).getUsername();
        String createTime = targetArticle.getCreateTime().toString();
        String updateTime = targetArticle.getUpdateTime().toString();
        String likes = targetArticle.getLikes().toString();
        String dislikes = targetArticle.getDislikes().toString();
        String collects = targetArticle.getCollects().toString();
        String seens = targetArticle.getSeens().toString();


        resp.put("author_id", authorId);
        resp.put("title", title);
        resp.put("content", content);
        resp.put("tag_name", tagName);
        resp.put("author_name", authorName);
        resp.put("create_time", createTime);
        resp.put("update_time", updateTime);
        resp.put("likes", likes);
        resp.put("dislikes", dislikes);
        resp.put("collects", collects);
        resp.put("seens", seens);
        resp.put("error_message", "success");

        return resp;
    }
}
