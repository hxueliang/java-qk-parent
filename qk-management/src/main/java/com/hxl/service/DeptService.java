package com.hxl.service;

import com.hxl.common.PageBean;
import com.hxl.dto.DeptDTO;
import com.hxl.pojo.Dept;

import java.util.List;

public interface DeptService {
    PageBean findByPageCondition(DeptDTO deptDTO);

    int deleteById(Integer id);

    int add(Dept dept);

    Dept findById(Integer id);

    int update(Dept dept);

    List<Dept> all();
}