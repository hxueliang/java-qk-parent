package com.hxl.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.hxl.common.PageBean;
import com.hxl.dto.RoleDTO;
import com.hxl.pojo.Role;


public interface RoleService extends IService<Role> {
    PageBean findByPageCondition(RoleDTO roleDTO);

    int deleteById(Integer id);
}
