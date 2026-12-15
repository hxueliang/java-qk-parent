package com.hxl.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.hxl.common.PageBean;
import com.hxl.dto.ClueDTO;
import com.hxl.pojo.Clue;

public interface ClueService extends IService<Clue> {
    PageBean findByPageCondition(ClueDTO clueDTO);

    void add(Clue clue);

    void assign(Integer clueId, Integer userId);

    Clue findById(Integer id);

    void follow(Clue clue);
}
