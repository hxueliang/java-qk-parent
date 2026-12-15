package com.hxl.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.hxl.common.PageBean;
import com.hxl.dto.ClueDTO;
import com.hxl.mapper.ClueMapper;
import com.hxl.pojo.Clue;
import com.hxl.service.ClueService;
import io.micrometer.common.util.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ClueServiceImpl extends ServiceImpl<ClueMapper, Clue> implements ClueService {
    @Autowired
    private ClueMapper clueMapper;

    @Override
    public PageBean findByPageCondition(ClueDTO clueDTO) {
        Page p = new Page(clueDTO.getPage(), clueDTO.getPageSize());

        clueMapper.findByPageCondition(p, clueDTO);
        return new PageBean(p.getTotal(), p.getRecords());
    }

    @Override
    public void add(Clue clue) {
        if (StringUtils.isBlank(clue.getPhone())) {
            throw new RuntimeException("请输入手机号");
        }

        if (clueMapper.exists(new LambdaQueryWrapper<Clue>().eq(Clue::getPhone, clue.getPhone()))) {
            throw new RuntimeException("该手机号已存在");
        }

        clueMapper.insert(clue);
    }

    @Override
    public void assign(Integer clueId, Integer userId) {
        // 1.查询线索是否存在
        Clue clue = getById(clueId);
        // 2.更新线索所有者
        clue.setUserId(userId);
        // 3.更新线索状态为待跟进
        clue.setStatus(2);
        // 4.更新线索
        saveOrUpdate(clue);
    }

    @Override
    public Clue findById(Integer id) {
        return clueMapper.findById(id);
    }
}
