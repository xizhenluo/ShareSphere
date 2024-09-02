package com.myBlog.backend.service.impl.noticeboard;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.myBlog.backend.mapper.NoticeboardMapper;
import com.myBlog.backend.pojo.Noticeboard;
import com.myBlog.backend.service.noticeboard.GetListNoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GetListNoticeServiceImpl implements GetListNoticeService {
    @Autowired
    private NoticeboardMapper noticeboardMapper;

    // 查看公告无需管理员身份
    @Override
    public List<Noticeboard> getListNotice() {

        QueryWrapper<Noticeboard> queryWrapper = new QueryWrapper<>();

        return noticeboardMapper.selectList(queryWrapper);
    }
}
