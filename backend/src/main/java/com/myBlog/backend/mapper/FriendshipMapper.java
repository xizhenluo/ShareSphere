package com.myBlog.backend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.myBlog.backend.pojo.Friendship;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface FriendshipMapper extends BaseMapper<Friendship> {
}
