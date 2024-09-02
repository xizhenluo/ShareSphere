package com.myBlog.backend.service.impl.userlist;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.myBlog.backend.mapper.UserMapper;
import com.myBlog.backend.pojo.User;
import com.myBlog.backend.service.impl.utils.UserDetailsImpl;
import com.myBlog.backend.service.userlist.GetUserlistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GetUserlistServiceImpl implements GetUserlistService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public List<User> getUserlist() {
        UsernamePasswordAuthenticationToken authenticationToken =
                (UsernamePasswordAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl loginUser = (UserDetailsImpl) authenticationToken.getPrincipal();
        User user = loginUser.getUser();

        if (!user.getIsAdmin()) {
            return null;
        }

        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        //空的queryWrapper能够返回全体数据
        return userMapper.selectList(queryWrapper);
    }
}
