package com.hxl.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.hxl.common.PageBean;
import com.hxl.dto.RoleDTO;
import com.hxl.mapper.RoleMapper;
import com.hxl.pojo.Role;
import com.hxl.service.RoleService;
import io.micrometer.common.util.StringUtils;
import org.springframework.stereotype.Service;

@Service
public class RoleServiceImpl extends ServiceImpl<RoleMapper, Role> implements RoleService {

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
}
