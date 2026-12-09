package com.hxl.service;

import com.hxl.common.PageBean;
import com.hxl.dto.RoleDTO;
import com.hxl.pojo.Role;

import java.util.List;


public interface RoleService {
    PageBean findByPageCondition(RoleDTO roleDTO);

    int deleteById(Integer id);

    int add(Role role);

    Role findById(Integer id);

    int update(Role role);

    List<Role> all();
}
