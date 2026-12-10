package com.hxl.controller;

import com.hxl.common.PageBean;
import com.hxl.common.Result;
import com.hxl.dto.UserDTO;
import com.hxl.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
