package com.hxl.common;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 该类用于统一应用结果相应结果包含三部分
 * code: 结果码
 * msg: 提示信息
 * data: 数据
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Result {
    private Integer code;
    private String msg;
    private Object data;


    public static Result ok() {
        return new Result(1, "操作成功", null);
    }

    public static Result ok(Object data) {
        return new Result(1, "操作成功", data);
    }

    public static Result ok(String msg) {
        return new Result(1, msg, null);
    }

    public static Result ok(String msg, Object data) {
        return new Result(1, msg, data);
    }

    public static Result ok(Integer code, String msg, Object data) {
        return new Result(code, msg, data);
    }

    public static Result error() {
        return new Result(0, "操作失败", null);
    }

    public static Result error(String msg) {
        return new Result(0, msg, null);
    }

    public static Result error(Integer code, String msg) {
        return new Result(code, msg, null);
    }

    public static Result error(Integer code, String msg, Object data) {
        return new Result(code, msg, data);
    }
}
