package com.hxl.service;

import com.hxl.common.PageBean;
import com.hxl.dto.CourseDTO;
import com.hxl.pojo.Course;
import org.springframework.stereotype.Service;

@Service
public interface CourseService {
    PageBean findByPageCondition(CourseDTO courseDTO);

    int deleteById(Integer id);

    int add(Course course);

    Course findById(Integer id);

    int update(Course course);
}