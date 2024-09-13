package com.myBlog.backend.service.impl.article;

import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.myBlog.backend.mapper.ArticleMapper;
import com.myBlog.backend.mapper.FriendshipMapper;
import com.myBlog.backend.mapper.TagMapper;
import com.myBlog.backend.mapper.UserMapper;
import com.myBlog.backend.pojo.Article;
import com.myBlog.backend.pojo.Friendship;
import com.myBlog.backend.pojo.User;
import com.myBlog.backend.service.article.GetListBlogService;
import com.myBlog.backend.service.impl.utils.UserDetailsImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class GetListBlogServiceImpl implements GetListBlogService {

    @Autowired
    private ArticleMapper articleMapper;
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private TagMapper tagMapper;
    @Autowired
    private FriendshipMapper friendshipMapper;

    @Override
    public JSONObject getListBlog(Map<String, String> data) {
        QueryWrapper<Article> queryWrapper = new QueryWrapper<>();

        if (data.get("author_id") != null) {
            queryWrapper.eq("author_id", data.get("author_id"));
        }
        List<Article> blogs = articleMapper.selectList(queryWrapper);
        JSONObject resp = new JSONObject();
        resp.put("numBlog", blogs.size());

        if (data.get("tag") != null) {
            // 之后要改成多选，即tag为字符串，需要解析成链表后用queryWrapper的in方法进行集合查找
            queryWrapper.eq("tag", data.get("tag"));
        }
        queryWrapper.orderByDesc("update_time"); //按照修改时间排序

        List<Article> filtedBlogs = articleMapper.selectList(queryWrapper);

        List<JSONObject> blogInfoList = new ArrayList<>();
        for (Article article : filtedBlogs) {
            JSONObject blogInfo = new JSONObject();
            blogInfo.put("id", article.getId());
            blogInfo.put("title", article.getTitle());
            blogInfo.put("tagName", tagMapper.selectById(article.getTag()).getTitle());
            blogInfo.put("authorId", article.getAuthorId());
            blogInfo.put("authorName", userMapper.selectById(article.getAuthorId()).getUsername());
            blogInfo.put("authorPhoto", userMapper.selectById(article.getAuthorId()).getPhoto());
            blogInfo.put("content", article.getContent());
            blogInfo.put("createTime", article.getCreateTime());
            blogInfo.put("updateTime", article.getUpdateTime());
            blogInfo.put("numLikes", article.getLikes());
            blogInfo.put("numDislikes", article.getDislikes());
            blogInfo.put("numCollects", article.getCollects());
            blogInfo.put("numSeens", article.getSeens());
            blogInfoList.add(blogInfo);
        }
        resp.put("blogInfoList", blogInfoList);

        return resp;
    }

    @Override
    public JSONObject getFollowListBlog() {
        UsernamePasswordAuthenticationToken authenticationToken =
                (UsernamePasswordAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl loginUser = (UserDetailsImpl) authenticationToken.getPrincipal();
        User user = loginUser.getUser();

        QueryWrapper<Friendship> queryWrapperFollow = new QueryWrapper<>();
        queryWrapperFollow.eq("user_id", user.getId()).eq("status", false);
        List<Friendship> followList = friendshipMapper.selectList(queryWrapperFollow);

        QueryWrapper<Article> queryWrapperBlog = new QueryWrapper<>();
        for (Friendship f : followList) {
            queryWrapperBlog.or(query -> query.eq("author_id",  f.getFollowId()));
        }
        queryWrapperBlog.orderByDesc("id"); //按照修改时间排序

        List<Article> blogs = articleMapper.selectList(queryWrapperBlog);
        JSONObject resp = new JSONObject();
//        resp.put("numBlog", blogs.size());

        List<JSONObject> blogInfoList = new ArrayList<>();
        for (Article article : blogs) {
            JSONObject blogInfo = new JSONObject();
            blogInfo.put("id", article.getId());
            blogInfo.put("title", article.getTitle());
            blogInfo.put("tagName", tagMapper.selectById(article.getTag()).getTitle());
            blogInfo.put("authorId", article.getAuthorId());
            blogInfo.put("authorName", userMapper.selectById(article.getAuthorId()).getUsername());
            blogInfo.put("authorPhoto", userMapper.selectById(article.getAuthorId()).getPhoto());
            blogInfo.put("content", article.getContent());
            blogInfo.put("createTime", article.getCreateTime());
            blogInfo.put("updateTime", article.getUpdateTime());
            blogInfo.put("numLikes", article.getLikes());
            blogInfo.put("numDislikes", article.getDislikes());
            blogInfo.put("numCollects", article.getCollects());
            blogInfo.put("numSeens", article.getSeens());
            blogInfoList.add(blogInfo);
        }
        resp.put("blogInfoList", blogInfoList);

        return resp;
    }
}
