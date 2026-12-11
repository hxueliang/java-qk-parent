package com.hxl.controller;

import com.hxl.common.Result;
import com.hxl.pojo.User;
import com.hxl.service.UserService;
import com.hxl.vo.LoginVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
public class LoginController {
    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public Result login(@RequestBody User user) {
        log.info("用户登录, 参数: {}", user);

        LoginVO vo = userService.login(user);

        return Result.ok("登录成功", vo);
    }
}
