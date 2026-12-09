package com.hxl.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hxl.common.PageBean;
import com.hxl.dto.CourseDTO;
import com.hxl.mapper.CourseMapper;
import com.hxl.pojo.Course;
import com.hxl.service.CourseService;
import io.micrometer.common.util.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {
    @Autowired
    private CourseMapper courseMapper;

    @Override
    public PageBean findByPageCondition(CourseDTO courseDTO) {
        Page p = new Page(courseDTO.getPage(), courseDTO.getPageSize());
        LambdaQueryWrapper<Course> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(StringUtils.isNotBlank(courseDTO.getName()), Course::getName, courseDTO.getName())
                .eq(ObjectUtils.isNotEmpty(courseDTO.getSubject()), Course::getSubject, courseDTO.getSubject())
                .eq(ObjectUtils.isNotEmpty(courseDTO.getTarget()), Course::getTarget, courseDTO.getTarget());
        courseMapper.selectPage(p, wrapper);
        return new PageBean(p.getTotal(), p.getRecords());
    }

    @Override
    public int deleteById(Integer id) {
        return courseMapper.deleteById(id);
    }

    @Override
    public int add(Course course) {
        LocalDateTime now = LocalDateTime.now();
        course.setCreateTime(now);
        course.setUpdateTime(now);
        return courseMapper.insert(course);
    }

    @Override
    public Course findById(Integer id) {
        return courseMapper.selectById(id);
    }

    @Override
    public int update(Course course) {
        course.setUpdateTime(LocalDateTime.now());
        return courseMapper.updateById(course);
    }

    @Override
    public List<Course> all() {
        return courseMapper.selectList(null);
    }

    @Override
    public List<Course> findBySubject(Integer subject) {
        LambdaQueryWrapper<Course> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ObjectUtils.isNotEmpty(subject), Course::getSubject, subject);
        return courseMapper.selectList(wrapper);
    }

}
