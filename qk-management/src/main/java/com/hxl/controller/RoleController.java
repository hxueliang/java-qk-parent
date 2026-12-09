package com.hxl.controller;

import com.hxl.common.PageBean;
import com.hxl.common.Result;
import com.hxl.dto.RoleDTO;
import com.hxl.service.RoleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
