package com.hxl.service.impl;

import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.hxl.common.PageBean;
import com.hxl.dto.UserDTO;
import com.hxl.mapper.UserMapper;
import com.hxl.pojo.User;
import com.hxl.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
    @Override
    public PageBean findByPageCondition(UserDTO userDTO) {
        userDTO.setStart((userDTO.getPage() - 1) * userDTO.getPageSize());
        List<User> rows = getBaseMapper().findByPageCondition(userDTO);
        long total = getBaseMapper().findByPageConditionCount(userDTO);
        PageBean pb = new PageBean(total, rows);

        return pb;
    }

    @Override
    public int findByPageConditionCount(UserDTO userDTO) {
        return 0;
    }
}
