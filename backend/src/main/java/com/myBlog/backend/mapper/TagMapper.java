package com.myBlog.backend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.myBlog.backend.pojo.Tag;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface TagMapper extends BaseMapper<Tag> {

}
