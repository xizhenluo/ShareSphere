package com.myBlog.backend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.myBlog.backend.pojo.ChatMessage;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ChatMessageMapper extends BaseMapper<ChatMessage> {

}
