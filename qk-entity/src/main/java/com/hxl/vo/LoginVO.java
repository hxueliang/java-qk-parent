package com.hxl.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginVO {
    private Integer id; // 用户ID
    private String username; // 用户名
    private String name; // 姓名
    private String image; // 头像访问路径
    private String roleLabel; // 角色标识
    private String token;
}
