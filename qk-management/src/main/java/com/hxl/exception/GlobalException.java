package com.hxl.exception;

import com.hxl.common.Result;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice // 标注这个类是全局异常类
public class GlobalException {
    @ExceptionHandler(Exception.class)
    public Result handleException(Exception e) {
        return Result.error("亲，服务器正忙呢~~");
    }
}
