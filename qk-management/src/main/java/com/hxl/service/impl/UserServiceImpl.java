package com.hxl.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.hxl.common.PageBean;
import com.hxl.dto.UserDTO;
import com.hxl.mapper.UserMapper;
import com.hxl.pojo.User;
import com.hxl.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.util.List;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
    @Override
    public PageBean findByPageCondition(UserDTO userDTO) {
        Page<User> p = new Page<>(userDTO.getPage(), userDTO.getPageSize());
        getBaseMapper().findByPageCondition(p, userDTO);

        // 密码置空
        p.getRecords().forEach(user -> user.setPassword(null));

        PageBean pb = new PageBean(p.getTotal(), p.getRecords());

        return pb;
    }

    @Override
    public void add(User user) {
        String asHex = DigestUtils.md5DigestAsHex((user.getUsername() + "_mock").getBytes());
        user.setPassword(asHex);
        saveOrUpdate(user);
    }

    @Override
    public List<User> findByRoleLabel(String roleLabel) {
        return getBaseMapper().findByRoleLabel(roleLabel);
    }

    @Override
    public List<User> findByDeptId(Integer deptId) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ObjectUtils.isNotEmpty(deptId), User::getDeptId, deptId);

        return getBaseMapper().selectList(wrapper);
    }
}
