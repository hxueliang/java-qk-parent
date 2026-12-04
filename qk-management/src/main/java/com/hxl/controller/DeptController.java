package com.hxl.controller;

import com.hxl.common.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/depts")
public class DeptController {
    @GetMapping
    public Result findAll(String name, Integer status, Integer page, Integer pageSize) {
        // http://localhost:8080/depts?name=hxl&status=1&page=1&pageSize=10
        return new Result(200, "查询成功", name + " " + status + " " + page + " " + pageSize);
    }
}
