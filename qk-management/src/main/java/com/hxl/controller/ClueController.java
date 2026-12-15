package com.hxl.controller;

import com.hxl.common.PageBean;
import com.hxl.common.Result;
import com.hxl.dto.ClueDTO;
import com.hxl.service.ClueService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/clues")
@Slf4j
public class ClueController {
    @Autowired
    private ClueService clueService;

    /**
     * 分页条件查询线索列表
     *
     * @param clueDTO 线索查询条件
     * @return 查询结果
     */
    @GetMapping
    public Result findByPageCondition(ClueDTO clueDTO) {
        log.info("分页条件查询线索列表, 参数: {}", clueDTO);

        PageBean pb = clueService.findByPageCondition(clueDTO);
        return Result.ok("查询成功", pb);
    }
}
