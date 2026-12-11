package com.hxl.controller;

import com.hxl.common.Result;
import com.hxl.pojo.User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
public class LoginController {
    @PostMapping("/login")
    public Result login(@RequestBody User user) {
        log.info("用户登录, 参数: {}", user);

        return Result.ok("");
    }
}
