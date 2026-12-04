package com.hxl.controller;

import com.hxl.common.PageBean;
import com.hxl.common.Result;
import com.hxl.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/depts")
public class DeptController {
    @Autowired
    private DeptService deptService;

    @GetMapping
    public Result findByPageCondition(
            String name,
            Integer status,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        // http://localhost:8080/depts?name=hxl&status=1&page=1&pageSize=10
        PageBean pb = deptService.findByPageCondition(name, status, page, pageSize);

        return pb != null ? Result.ok("查询成功", pb) : Result.error("查询失败");
    }
}
