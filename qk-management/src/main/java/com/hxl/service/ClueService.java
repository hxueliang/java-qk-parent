package com.hxl.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.hxl.common.PageBean;
import com.hxl.dto.ClueDTO;
import com.hxl.dto.ClueFalseDTO;
import com.hxl.pojo.Clue;
import org.springframework.transaction.annotation.Transactional;

public interface ClueService extends IService<Clue> {
    PageBean findByPageCondition(ClueDTO clueDTO);

    void add(Clue clue);

    void assign(Integer clueId, Integer userId);

    Clue findById(Integer id);

    @Transactional(rollbackFor = Exception.class)
    void follow(Clue clue);

    @Transactional(rollbackFor = Exception.class)
    void falseClue(Integer id, ClueFalseDTO clueFalseDTO);

    @Transactional(rollbackFor = Exception.class)
    void toBusiness(Integer id);

    PageBean pool(ClueDTO clueDTO);
}
