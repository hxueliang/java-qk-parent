package com.hxl.controller;

import com.hxl.common.PageBean;
import com.hxl.common.Result;
import com.hxl.dto.RoleDTO;
import com.hxl.pojo.Role;
import com.hxl.service.RoleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/roles")
@Slf4j
public class RoleController {
    @Autowired
    private RoleService roleService;

    /**
     * 根据条件分页查询角色列表
     *
     * @param roleDTO 角色查询条件
     * @return 查询结果
     */
    @GetMapping
    public Result findByPageCondition(RoleDTO roleDTO) {
        log.info("分页查询角色列表, 参数: {}", roleDTO);

        PageBean pb = roleService.findByPageCondition(roleDTO);

        return pb != null ? Result.ok("查询成功", pb) : Result.error("查询失败");
    }

    /**
     * 删除角色
     *
     * @param id 角色id
     * @return 删除结果
     */
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable("id") Integer id) {
        log.info("删除角色, 参数: {}", id);

        boolean flag = roleService.removeById(id);

        return flag ? Result.ok("删除成功", id) : Result.error("删除失败");
    }

    /**
     * 添加角色
     *
     * @param role 角色对象
     * @return 添加结果
     */
    @PostMapping
    public Result add(@RequestBody Role role) {
        log.info("添加角色, 参数: {}", role);
        role.setCreateTime(LocalDateTime.now());
        role.setUpdateTime(LocalDateTime.now());

        boolean flag = roleService.saveOrUpdate(role);

        return flag ? Result.ok("添加成功", role) : Result.error("添加失败");
    }

    /**
     * 根据id查询角色
     *
     * @param id 角色id
     * @return 查询结果
     */
    @GetMapping("/{id}")
    public Result findById(@PathVariable("id") Integer id) {
        log.info("根据id查询角色, 参数: {}", id);

        Role role = roleService.getById(id);

        return role != null ? Result.ok("查询成功", role) : Result.error("查询失败");
    }

    /**
     * 更新角色
     *
     * @param role 角色对象
     * @return 更新结果
     */
    @PutMapping
    public Result update(@RequestBody Role role) {
        log.info("更新角色, 参数: {}", role);

        boolean flag = roleService.saveOrUpdate(role);

        return flag ? Result.ok("更新成功", role) : Result.error("更新失败");
    }

    /**
     * 查询所有角色列表
     *
     * @return 所有角色列表
     */
    @GetMapping("/list")
    public Result all() {
        log.info("查询所有角色列表");

        List<Role> all = roleService.list();

        return all != null ? Result.ok("查询成功", all) : Result.error("查询失败");
    }
}
