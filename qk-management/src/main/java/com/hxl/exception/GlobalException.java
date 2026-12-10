package com.hxl.exception;

import com.hxl.common.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice // 标注这个类是全局异常类
@Slf4j
public class GlobalException {
    @ExceptionHandler(Exception.class)
    public Result handleException(Exception e) {
        log.error("GlobalException-handleException", e);
        return Result.error(e.getMessage());
    }
}
