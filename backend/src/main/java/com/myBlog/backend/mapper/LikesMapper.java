package com.myBlog.backend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.myBlog.backend.pojo.Likes;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface LikesMapper extends BaseMapper<Likes> {
}
