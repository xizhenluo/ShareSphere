package com.myBlog.backend.service.impl.article;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.myBlog.backend.mapper.ArticleMapper;
import com.myBlog.backend.mapper.CollectMapper;
import com.myBlog.backend.mapper.DislikesMapper;
import com.myBlog.backend.mapper.LikesMapper;
import com.myBlog.backend.pojo.*;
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
    @Autowired
    private LikesMapper likesMapper;
    @Autowired
    private DislikesMapper dislikesMapper;
    @Autowired
    private CollectMapper collectMapper;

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
                new Date(),
                targetArticle.getLikes(),
                targetArticle.getDislikes(),
                targetArticle.getCollects(),
                targetArticle.getSeens()
        );
        articleMapper.updateById(article);
        map.put("error_message", "success");
        return map;
    }

    @Override
    public Map<String, String> likeBlog(Map<String, String> data) {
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

        QueryWrapper<Likes> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("blog_id", articleId).eq("user_id", user.getId());
        Likes like = likesMapper.selectOne(queryWrapper);
        if (like == null) { // 如果并不存在这个点赞关系，直接新建
            Likes newLike = new Likes(
                    null,
                    user.getId(),
                    articleId,
                    null
            );
            likesMapper.insert(newLike);
        } else if (like.getStatus()) { // 否则，虽然存在但已经假删，就更新
            Likes newLike = new Likes(
                    like.getId(),
                    like.getUserId(),
                    like.getBlogId(),
                    false
            );
            likesMapper.updateById(newLike);
        } else { // 否则，存在且有效，就报错
            map.put("error_message", "已经点赞该博文");
            return map;
        }

        int likes = targetArticle.getLikes() + 1;
        Article article = new Article(
                targetArticle.getId(),
                targetArticle.getTitle(),
                targetArticle.getTag(),
                targetArticle.getAuthorId(),
                targetArticle.getContent(),
                targetArticle.getCreateTime(),
                targetArticle.getUpdateTime(),
                likes,
                targetArticle.getDislikes(),
                targetArticle.getCollects(),
                targetArticle.getSeens()
        );
        articleMapper.updateById(article);

        map.put("error_message", "success");
        return map;
    }

    @Override
    public Map<String, String> dislikeBlog(Map<String, String> data) {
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

        QueryWrapper<Dislikes> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("blog_id", articleId).eq("user_id", user.getId());
        Dislikes dislike = dislikesMapper.selectOne(queryWrapper);
        if (dislike == null) {
            Dislikes newDislike = new Dislikes(
                    null,
                    user.getId(),
                    articleId,
                    null
            );
            dislikesMapper.insert(newDislike);
        } else if (dislike.getStatus()) {
            Dislikes newDislike = new Dislikes(
                    dislike.getId(),
                    dislike.getUserId(),
                    dislike.getBlogId(),
                    false
            );
            dislikesMapper.updateById(newDislike);
        } else {
            map.put("error_message", "已经点踩该博文");
            return map;
        }

        int dislikes = targetArticle.getDislikes() + 1;
        Article article = new Article(
                targetArticle.getId(),
                targetArticle.getTitle(),
                targetArticle.getTag(),
                targetArticle.getAuthorId(),
                targetArticle.getContent(),
                targetArticle.getCreateTime(),
                targetArticle.getUpdateTime(),
                targetArticle.getLikes(),
                dislikes,
                targetArticle.getCollects(),
                targetArticle.getSeens()
        );
        articleMapper.updateById(article);

        map.put("error_message", "success");
        return map;
    }

    @Override
    public Map<String, String> undoLikeBlog(Map<String, String> data) {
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

        QueryWrapper<Likes> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("blog_id", articleId).eq("user_id", user.getId());
        Likes like = likesMapper.selectOne(queryWrapper);
        if (like == null || like.getStatus()) { //如果不存在这个点赞关系，或者存在但已经假删，则报错
            map.put("error_message", "当前未点赞该博文");
            return map;
        } else { // 否则，这条点赞关系存在且有效，直接假删
            int likes = targetArticle.getLikes() - 1;
            Article article = new Article(
                    targetArticle.getId(),
                    targetArticle.getTitle(),
                    targetArticle.getTag(),
                    targetArticle.getAuthorId(),
                    targetArticle.getContent(),
                    targetArticle.getCreateTime(),
                    targetArticle.getUpdateTime(),
                    likes,
                    targetArticle.getDislikes(),
                    targetArticle.getCollects(),
                    targetArticle.getSeens()
            );
            articleMapper.updateById(article);

            Likes newLike = new Likes(
                    like.getId(),
                    like.getUserId(),
                    like.getBlogId(),
                    true
            );
            likesMapper.updateById(newLike);
        }
        map.put("error_message", "success");
        return map;
    }

    @Override
    public Map<String, String> undoDislikeBlog(Map<String, String> data) {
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

        QueryWrapper<Dislikes> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("blog_id", articleId).eq("user_id", user.getId());
        Dislikes dislike = dislikesMapper.selectOne(queryWrapper);
        if (dislike == null || dislike.getStatus()) {
            map.put("error_message", "当前并未点踩该博文");
            return map;
        } else {
            int dislikes = targetArticle.getDislikes() - 1;
            Article article = new Article(
                    targetArticle.getId(),
                    targetArticle.getTitle(),
                    targetArticle.getTag(),
                    targetArticle.getAuthorId(),
                    targetArticle.getContent(),
                    targetArticle.getCreateTime(),
                    targetArticle.getUpdateTime(),
                    targetArticle.getLikes(),
                    dislikes,
                    targetArticle.getCollects(),
                    targetArticle.getSeens()
            );
            articleMapper.updateById(article);

            Dislikes newDislike = new Dislikes(
                    dislike.getId(),
                    dislike.getUserId(),
                    dislike.getBlogId(),
                    true
            );
            dislikesMapper.updateById(newDislike);
        }
        map.put("error_message", "success");
        return map;
    }

    @Override
    public Map<String, String> collectBlog(Map<String, String> data) {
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

        QueryWrapper<Collect> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("blog_id", articleId).eq("user_id", user.getId());
        Collect collect = collectMapper.selectOne(queryWrapper);
        if (collect == null) {
            Collect newCollect = new Collect(
                    null,
                    user.getId(),
                    articleId,
                    null
            );
            collectMapper.insert(newCollect);
        } else if (collect.getStatus()) {
            Collect newCollect = new Collect(
                    collect.getId(),
                    collect.getUserId(),
                    collect.getBlogId(),
                    false
            );
            collectMapper.updateById(newCollect);
        } else {
            map.put("error_message", "已经取消收藏该博文");
            return map;
        }

        int collects = targetArticle.getCollects() + 1;
        Article article = new Article(
                targetArticle.getId(),
                targetArticle.getTitle(),
                targetArticle.getTag(),
                targetArticle.getAuthorId(),
                targetArticle.getContent(),
                targetArticle.getCreateTime(),
                targetArticle.getUpdateTime(),
                targetArticle.getLikes(),
                targetArticle.getDislikes(),
                collects,
                targetArticle.getSeens()
        );
        articleMapper.updateById(article);

        map.put("error_message", "success");
        return map;
    }

    @Override
    public Map<String, String> undoCollectBlog(Map<String, String> data) {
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

        QueryWrapper<Collect> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("blog_id", articleId).eq("user_id", user.getId());
        Collect collect = collectMapper.selectOne(queryWrapper);
        if (collect == null || collect.getStatus()) { //如果不存在这个点赞关系，或者存在但已经假删，则报错
            map.put("error_message", "当前未收藏该博文");
            return map;
        } else { // 否则，这条收藏关系存在且有效，直接假删
            int collects = targetArticle.getCollects() - 1;
            Article article = new Article(
                    targetArticle.getId(),
                    targetArticle.getTitle(),
                    targetArticle.getTag(),
                    targetArticle.getAuthorId(),
                    targetArticle.getContent(),
                    targetArticle.getCreateTime(),
                    targetArticle.getUpdateTime(),
                    targetArticle.getLikes(),
                    targetArticle.getDislikes(),
                    collects,
                    targetArticle.getSeens()
            );
            articleMapper.updateById(article);

            Collect newCollect = new Collect(
                    collect.getId(),
                    collect.getUserId(),
                    collect.getBlogId(),
                    true
            );
            collectMapper.updateById(newCollect);
        }
        map.put("error_message", "success");
        return map;
    }

    @Override
    public Map<String, String> seeBlog(Map<String, String> data) {
        Map<String, String> map = new HashMap<>();
        int articleId = Integer.parseInt(data.get("blog_id"));
        Article targetArticle = articleMapper.selectById(articleId);
        if (targetArticle == null) {
            map.put("error_message", "目标博文不存在或已被删除");
            return map;
        }

        int seens = targetArticle.getSeens() + 1;
        Article article = new Article(
                targetArticle.getId(),
                targetArticle.getTitle(),
                targetArticle.getTag(),
                targetArticle.getAuthorId(),
                targetArticle.getContent(),
                targetArticle.getCreateTime(),
                targetArticle.getUpdateTime(),
                targetArticle.getLikes(),
                targetArticle.getDislikes(),
                targetArticle.getCollects(),
                seens
        );
        articleMapper.updateById(article);
        map.put("error_message", "success");
        return map;
    }
}
