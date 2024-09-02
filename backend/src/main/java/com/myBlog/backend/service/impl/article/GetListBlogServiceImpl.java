package com.myBlog.backend.service.impl.article;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.myBlog.backend.mapper.ArticleMapper;
import com.myBlog.backend.pojo.Article;
import com.myBlog.backend.service.article.GetListBlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class GetListBlogServiceImpl implements GetListBlogService {

    @Autowired
    private ArticleMapper articleMapper;

    @Override
    public List<Article> getListBlog(Map<String, String> data) {
        QueryWrapper<Article> queryWrapper = new QueryWrapper<>();
        if (data.get("author_id") != null) {
            queryWrapper.eq("author_id", data.get("author_id"));
        }
        if (data.get("tag") != null) {
            // 之后要改成多选，即tag为字符串，需要解析成链表后用queryWrapper的in方法进行集合查找
            queryWrapper.eq("tag", data.get("tag"));
        }
        queryWrapper.orderByDesc("update_time"); //按照修改时间排序

        return articleMapper.selectList(queryWrapper);
    }
}
