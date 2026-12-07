package com.hxl.controller;

import com.hxl.common.PageBean;
import com.hxl.common.Result;
import com.hxl.pojo.Dept;
import com.hxl.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/depts")
public class DeptController {
    @Autowired
    private DeptService deptService;

    /**
     * 根据条件分页查询部门信息
     *
     * @param name     部门名称
     * @param status   部门状态
     * @param page     当前页码
     * @param pageSize 每页大小
     * @return 查询结果
     */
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

    @DeleteMapping("/{id}")
    public Result deleteById(@PathVariable("id") Integer id) {
        // http://localhost:8080/depts/1
        int i = deptService.deleteById(id);
        return i > 0 ? Result.ok("删除成功", id) : Result.error("删除失败");
    }

    @PostMapping
    public Result add(@RequestBody Dept dept) {
        // http://localhost:8080/depts
        int add = deptService.add(dept);
        return add > 0 ? Result.ok("添加成功", dept) : Result.error("添加失败");
    }
}
