package com.hxl.controller;

import com.hxl.common.PageBean;
import com.hxl.common.Result;
import com.hxl.dto.ClueDTO;
import com.hxl.dto.ClueFalseDTO;
import com.hxl.pojo.Clue;
import com.hxl.service.ClueService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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

    /**
     * 添加线索
     *
     * @param clue 线索对象
     * @return 添加结果
     */
    @PostMapping
    public Result add(@RequestBody Clue clue) {
        log.info("添加线索, 参数: {}", clue);

        clueService.add(clue);

        return Result.ok("添加成功");
    }

    /**
     * 分配线索
     *
     * @param clueId 线索ID
     * @param userId 用户ID
     * @return 操作结果
     */
    @PutMapping("/assign/{clueId}/{userId}")
    public Result assign(@PathVariable Integer clueId, @PathVariable Integer userId) {
        log.info("分配, 参数: {}", clueId, userId);

        clueService.assign(clueId, userId);

        return Result.ok("分配成功");
    }

    /**
     * 根据ID查询线索
     */
    @GetMapping("/{id}")
    public Result findById(@PathVariable Integer id) {
        log.info("根据ID查询线索, 参数: {}", id);

        Clue clue = clueService.findById(id);

        return Result.ok("查询成功", clue);
    }

    /**
     * 跟进线索
     *
     * @param clue 线索对象
     * @return 操作结果
     */
    @PutMapping
    public Result follow(@RequestBody Clue clue) {
        log.info("跟进线索, 参数: {}", clue);

        clueService.follow(clue);

        return Result.ok("跟进成功");
    }

    /**
     * 虚假线索
     *
     * @param id           线索ID
     * @param clueFalseDTO 虚假线索DTO
     * @return 操作结果
     */
    @PutMapping("/false/{id}")
    public Result falseClue(@PathVariable Integer id, @RequestBody ClueFalseDTO clueFalseDTO) {
        log.info("虚假线索, 参数: {}", id, clueFalseDTO);

        clueService.falseClue(id, clueFalseDTO);

        return Result.ok("设置虚假线索成功");
    }

    /**
     * 转换为商机
     *
     * @param id 线索ID
     * @return 操作结果
     */
    @PutMapping("/toBusiness/{id}")
    public Result toBusiness(@PathVariable Integer id) {
        log.info("转换为商机, 参数: {}", id);

        clueService.toBusiness(id);

        return Result.ok("转换为商机成功");
    }

    /**
     * 查询线索池
     *
     * @param clueDTO 线索查询条件
     * @return 查询结果
     */
    @GetMapping("/pool")
    public Result pool(ClueDTO clueDTO) {
        log.info("查询线索池, 参数: {}", clueDTO);

        PageBean pb = clueService.pool(clueDTO);

        return Result.ok("查询成功", pb);
    }
}
