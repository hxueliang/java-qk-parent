package com.hxl.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hxl.common.PageBean;
import com.hxl.dto.RoleDTO;
import com.hxl.mapper.RoleMapper;
import com.hxl.pojo.Role;
import com.hxl.service.RoleService;
import io.micrometer.common.util.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RoleServiceImpl implements RoleService {
    @Autowired
    private RoleMapper roleMapper;

    @Override
    public PageBean findByPageCondition(RoleDTO roleDTO) {
        Page p = new Page(roleDTO.getPage(), roleDTO.getPageSize());
        LambdaQueryWrapper<Role> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(StringUtils.isNotBlank(roleDTO.getName()), Role::getName, roleDTO.getName())
                .eq(StringUtils.isNotBlank(roleDTO.getLabel()), Role::getLabel, roleDTO.getLabel());
        roleMapper.selectPage(p, wrapper);
        return new PageBean(p.getTotal(), p.getRecords());
    }

    @Override
    public int deleteById(Integer id) {
        return roleMapper.deleteById(id);
    }

    @Override
    public int add(Role role) {
        LocalDateTime now = LocalDateTime.now();
        role.setCreateTime(now);
        role.setUpdateTime(now);
        return roleMapper.insert(role);
    }

    @Override
    public Role findById(Integer id) {
        return roleMapper.selectById(id);
    }

    @Override
    public int update(Role role) {
        role.setUpdateTime(LocalDateTime.now());
        return roleMapper.updateById(role);
    }

    @Override
    public List<Role> all() {
        return roleMapper.selectList(null);
    }
}
