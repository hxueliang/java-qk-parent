package com.hxl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hxl.dto.ClueDTO;
import com.hxl.pojo.Clue;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ClueMapper extends BaseMapper<Clue> {
    Page<Clue> findByPageCondition(Page<Clue> page, ClueDTO clueDTO);

    Clue findById(Integer id);

    Page<Clue> pool(Page<Clue> page, ClueDTO clueDTO);
}
