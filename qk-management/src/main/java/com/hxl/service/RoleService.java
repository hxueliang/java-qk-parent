package com.hxl.service;

import com.hxl.common.PageBean;
import com.hxl.dto.RoleDTO;


public interface RoleService {
    PageBean findByPageCondition(RoleDTO roleDTO);

    int deleteById(Integer id);
}
