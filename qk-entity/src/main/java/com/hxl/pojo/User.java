package com.hxl.pojo;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    private Integer id; // 用户id
    private String username; // 用户名
    // @JsonIgnore // 响应类屏蔽该字段
    private String password; // 密码
    private String name; // 姓名
    private String phone; // 手机
    private String email; // 邮箱
    private Integer gender; // 性别
    private Integer status; // 状态
    private Integer deptId; // 部门id
    private Integer roleId; // 角色id
    private String image; // 头像
    private String remark; // 备注
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime; // 创建时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime; // 更新时间
    @TableField(exist = false)
    private String deptName; // 部门名称
    @TableField(exist = false)
    private String roleName; // 角色名称
    @TableField(exist = false)
    private String roleLabel; // 角色标签
    @TableField(exist = false)
    private String record; // 跟进记录
}
