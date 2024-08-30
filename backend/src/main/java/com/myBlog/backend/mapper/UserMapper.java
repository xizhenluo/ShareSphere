package com.myBlog.backend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.myBlog.backend.pojo.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {

}
