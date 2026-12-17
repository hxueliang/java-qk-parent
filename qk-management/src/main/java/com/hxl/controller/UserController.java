package com.hxl.controller;

import com.hxl.common.PageBean;
import com.hxl.common.Result;
import com.hxl.dto.UserDTO;
import com.hxl.pojo.User;
import com.hxl.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/users")
@Slf4j
public class UserController {
    @Autowired
    private UserService userService;

    /**
     * 分页查询用户列表
     *
     * @param userDTO 用户查询条件
     * @return
     */
    @GetMapping
    public Result findByPageCondition(UserDTO userDTO) {
        log.info("分页查询用户列表, 参数: {}", userDTO);

        PageBean pb = userService.findByPageCondition(userDTO);

        return pb != null ? Result.ok("查询成功", pb) : Result.error("查询失败");
    }

    /**
     * 根据ids删除用户
     *
     * @param ids 用户id，多个用逗号分隔
     * @return 删除结果
     */
    @DeleteMapping("/{ids}")
    public Result deleteByIds(@PathVariable("ids") String ids) {
        log.info("根据ids删除用户, 参数: {}", ids);

        userService.removeByIds(Arrays.asList(ids.split(",")));

        return Result.ok("删除成功", null);
    }

    /**
     * 添加用户
     *
     * @param user 用户对象
     * @return 添加结果
     */
    @PostMapping
    public Result add(@RequestBody User user) {
        log.info("添加用户, 参数: {}", user);

        userService.add(user);

        return Result.ok("添加成功", null);
    }

    /**
     * 修改用户
     *
     * @param user 用户对象
     * @return 修改结果
     */
    @PutMapping
    public Result update(@RequestBody User user) {
        log.info("修改用户, 参数: {}", user);

        userService.saveOrUpdate(user);

        return Result.ok("修改成功", null);
    }

    /**
     * 根据id查询用户详情
     *
     * @param id 用户id
     * @return 用户详情
     */
    @GetMapping("/{id}")
    public Result findById(@PathVariable("id") Integer id) {
        log.info("根据id查询用户详情, 参数: {}", id);

        User user = userService.getById(id);
        return user != null ? Result.ok("查询成功", user) : Result.error("查询失败");
    }


    /**
     * 查询所有用户
     *
     * @return 所有用户
     */
    @GetMapping("/list")
    public Result all() {
        log.info("查询所有用户");

        List<User> list = userService.list();

        return list != null ? Result.ok("查询成功", list) : Result.error("查询失败");
    }

    /**
     * 根据角色查询用户
     *
     * @param roleLabel 角色标签
     * @return 查询结果
     */
    @GetMapping("/role/{roleLabel}")
    public Result findByRoleLabel(@PathVariable String roleLabel) {
        log.info("根据角色查询用户");

        List<User> list = userService.findByRoleLabel(roleLabel);

        return list != null ? Result.ok("查询成功", list) : Result.error("查询失败");
    }

    /**
     * 根据部门id查询用户
     *
     * @param deptId 部门id
     * @return 查询结果
     */
    @GetMapping("/dept/{deptId}")
    public Result findByDeptId(@PathVariable Integer deptId) {
        log.info("根据部门id查询用户, 参数: {}", deptId);

        List<User> list = userService.findByDeptId(deptId);

        return list != null ? Result.ok("查询成功", list) : Result.error("查询失败");
    }
}
