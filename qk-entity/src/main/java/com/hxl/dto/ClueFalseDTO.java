package com.hxl.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClueFalseDTO {
    private Integer reason; // 原因
    private String remark; // 备注说明
}
