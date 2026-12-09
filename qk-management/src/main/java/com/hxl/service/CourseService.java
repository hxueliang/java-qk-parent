package com.hxl.service;

import com.hxl.common.PageBean;
import com.hxl.dto.CourseDTO;
import com.hxl.pojo.Course;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CourseService {
    PageBean findByPageCondition(CourseDTO courseDTO);

    int deleteById(Integer id);

    int add(Course course);

    Course findById(Integer id);

    int update(Course course);

    List<Course> all();

    List<Course> findBySubject(Integer subject);
}