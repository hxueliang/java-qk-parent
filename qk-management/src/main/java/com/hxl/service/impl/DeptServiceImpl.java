package com.hxl.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hxl.common.PageBean;
import com.hxl.dto.DeptDTO;
import com.hxl.mapper.DeptMapper;
import com.hxl.pojo.Dept;
import com.hxl.pojo.User;
import com.hxl.service.DeptService;
import com.hxl.service.UserService;
import io.micrometer.common.util.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DeptServiceImpl implements DeptService {
    @Autowired
    private DeptMapper deptMapper;

    @Autowired
    private UserService userService;

    @Override
    public PageBean findByPageCondition(DeptDTO deptDTO) {
        Page p = new Page(deptDTO.getPage(), deptDTO.getPageSize());
        LambdaQueryWrapper<Dept> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(StringUtils.isNotBlank(deptDTO.getName()), Dept::getName, deptDTO.getName())
                .eq(ObjectUtils.isNotEmpty(deptDTO.getStatus()), Dept::getStatus, deptDTO.getStatus());
        deptMapper.selectPage(p, wrapper);
        return new PageBean(p.getTotal(), p.getRecords());
    }

    @Override
    public int deleteById(Integer id) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getDeptId, id);
        long count = userService.count(wrapper);
        if (count > 0) {
            throw new RuntimeException("该部门下存在员工，无法删除");
        }

        return deptMapper.deleteById(id);
    }

    @Override
    public int add(Dept dept) {
        LocalDateTime now = LocalDateTime.now();
        dept.setCreateTime(now);
        dept.setUpdateTime(now);
        return deptMapper.insert(dept);
    }

    @Override
    public Dept findById(Integer id) {
        return deptMapper.selectById(id);
    }

    @Override
    public int update(Dept dept) {
        dept.setUpdateTime(LocalDateTime.now());
        return deptMapper.updateById(dept);
    }

    @Override
    public List<Dept> all() {
        return deptMapper.selectList(null);
    }
}
