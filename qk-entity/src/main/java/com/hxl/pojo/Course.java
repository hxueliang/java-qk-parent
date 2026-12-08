package com.hxl.pojo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Course {
    /**
     * 课程id
     */
    private Integer id;
    /**
     * 课程科目
     */
    private Integer subject;
    /**
     * 课程名称
     */
    private String name;
    /**
     * 课程价格
     */
    private Double price;
    /**
     * 课程目标
     */
    private Integer target;
    /**
     * 课程描述
     */
    private String description;
    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime createTime;
    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime updateTime;
}
