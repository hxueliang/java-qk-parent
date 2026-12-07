package com.hxl.service;

import com.hxl.common.PageBean;

public interface DeptService {
    PageBean findByPageCondition(String name, Integer status, Integer page, Integer pageSize);

    Integer deleteById(Integer id);
}