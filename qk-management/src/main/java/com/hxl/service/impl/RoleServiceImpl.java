package com.hxl.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.hxl.common.PageBean;
import com.hxl.dto.RoleDTO;
import com.hxl.mapper.RoleMapper;
import com.hxl.pojo.Role;
import com.hxl.pojo.User;
import com.hxl.service.RoleService;
import com.hxl.service.UserService;
import io.micrometer.common.util.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RoleServiceImpl extends ServiceImpl<RoleMapper, Role> implements RoleService {
    @Autowired
    private UserService userService;

    @Override
    public PageBean findByPageCondition(RoleDTO roleDTO) {
        Page p = new Page(roleDTO.getPage(), roleDTO.getPageSize());
        LambdaQueryWrapper<Role> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(StringUtils.isNotBlank(roleDTO.getName()), Role::getName, roleDTO.getName())
                .eq(StringUtils.isNotBlank(roleDTO.getLabel()), Role::getLabel, roleDTO.getLabel());
        // getBaseMapper().selectPage(p, wrapper);
        page(p, wrapper);
        return new PageBean(p.getTotal(), p.getRecords());
    }

    @Override
    public int deleteById(Integer id) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getRoleId, id);
        long count = userService.count(wrapper);
        if (count > 0) {
            throw new RuntimeException("该角色下存在员工，无法删除");
        }

        int i = getBaseMapper().deleteById(id);
        return i;
    }
}
