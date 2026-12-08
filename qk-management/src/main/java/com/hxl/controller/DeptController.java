package com.hxl.controller;

import com.hxl.common.PageBean;
import com.hxl.common.Result;
import com.hxl.dto.DeptDTO;
import com.hxl.pojo.Dept;
import com.hxl.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/depts")
@Slf4j
public class DeptController {
    @Autowired
    private DeptService deptService;

    /**
     * 根据条件分页查询部门列表
     *
     * @param deptDTO 部门查询条件
     * @return 查询结果
     */
    @GetMapping
    public Result findByPageCondition(DeptDTO deptDTO) {
        // http://localhost:8080/depts?name=hxl&status=1&page=1&pageSize=10
        log.info("分页查询部门列表, 参数: {}", deptDTO);

        PageBean pb = deptService.findByPageCondition(deptDTO);

        return pb != null ? Result.ok("查询成功", pb) : Result.error("查询失败");
    }

    /**
     * 根据id查询部门详情
     *
     * @param id 部门id
     * @return 部门详情
     */
    @GetMapping("/{id}")
    public Result findById(@PathVariable("id") Integer id) {
        // http://localhost:8080/depts/1
        log.info("根据id查询部门详情, 参数: {}", id);

        Dept dept = deptService.findById(id);
        return dept != null ? Result.ok("查询成功", dept) : Result.error("查询失败");
    }

    /**
     * 根据ID删除部门信息
     *
     * @param id 部门id
     * @return 删除结果
     */
    @DeleteMapping("/{id}")
    public Result deleteById(@PathVariable("id") Integer id) {
        // http://localhost:8080/depts/1
        log.info("根据ID删除部门信息, 参数: {}", id);

        int i = deptService.deleteById(id);
        return i > 0 ? Result.ok("删除成功", id) : Result.error("删除失败");
    }

    /**
     * 添加部门信息
     *
     * @param dept 部门信息
     * @return 添加结果
     */
    @PostMapping
    public Result add(@RequestBody Dept dept) {
        // http://localhost:8080/depts
        log.info("添加部门信息, 参数: {}", dept);

        int add = deptService.add(dept);
        return add > 0 ? Result.ok("添加成功", dept) : Result.error("添加失败");
    }

    /**
     * 修改部门信息
     *
     * @param dept 部门信息
     * @return 修改结果
     */
    @PutMapping
    public Result update(@RequestBody Dept dept) {
        // http://localhost:8080/depts
        log.info("修改部门信息, 参数: {}", dept);

        int update = deptService.update(dept);
        return update > 0 ? Result.ok("修改成功", dept) : Result.error("修改失败");
    }

    /**
     * 查询所有部门列表
     *
     * @return 所有部门列表
     */
    @GetMapping("/list")
    public Result all() {
        // http://localhost:8080/depts/list
        log.info("查询所有部门列表");

        List<Dept> depts = deptService.all();
        return depts != null ? Result.ok("查询成功", depts) : Result.error("查询失败");
    }
}
