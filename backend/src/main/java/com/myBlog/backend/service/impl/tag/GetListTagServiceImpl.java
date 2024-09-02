package com.myBlog.backend.service.impl.tag;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.myBlog.backend.mapper.TagMapper;
import com.myBlog.backend.pojo.Tag;
import com.myBlog.backend.service.tag.GetListTagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class GetListTagServiceImpl implements GetListTagService {
    @Autowired
    private TagMapper tagMapper;

    @Override
    public List<Tag> getListTag() {

        QueryWrapper<Tag> queryWrapper = new QueryWrapper<>();

        return tagMapper.selectList(queryWrapper);
    }
}
