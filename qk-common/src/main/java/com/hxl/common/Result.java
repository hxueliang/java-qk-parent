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
}
