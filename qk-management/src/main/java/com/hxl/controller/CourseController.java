package com.hxl.controller;

import com.hxl.common.PageBean;
import com.hxl.common.Result;
import com.hxl.dto.CourseDTO;
import com.hxl.pojo.Course;
import com.hxl.service.CourseService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
@Slf4j
public class CourseController {
    @Autowired
    private CourseService courseService;

    /**
     * 分页查询课程列表
     *
     * @param courseDTO 课程查询条件
     * @return 查询结果
     */
    @GetMapping
    public Result findByPageCondition(CourseDTO courseDTO) {
        log.info("分页查询课程列表, 参数: {}", courseDTO);

        PageBean pb = courseService.findByPageCondition(courseDTO);
        log.info("分页查询课程列表, 结果: {}", pb);

        return pb != null ? Result.ok("查询成功", pb) : Result.error("查询失败");
    }

    /**
     * 根据ID删除课程信息
     *
     * @param id 课程id
     * @return 删除结果
     */
    @DeleteMapping("/{id}")
    public Result deleteById(@PathVariable("id") Integer id) {
        log.info("根据ID删除课程信息, 参数: {}", id);

        int i = courseService.deleteById(id);
        return i > 0 ? Result.ok("删除成功", id) : Result.error("删除失败");
    }

    /**
     * 添加课程
     *
     * @param course 课程信息
     * @return 添加结果
     */
    @PostMapping
    public Result add(@RequestBody Course course) {
        log.info("添加课程, 参数: {}", course);

        int add = courseService.add(course);
        return add > 0 ? Result.ok("添加成功", course) : Result.error("添加失败");
    }

    /**
     * 根据id查询课程
     *
     * @param id 课程id
     * @return 课程
     */
    @GetMapping("/{id}")
    public Result findById(@PathVariable("id") Integer id) {
        log.info("根据id查询课程, 参数: {}", id);

        Course course = courseService.findById(id);
        return course != null ? Result.ok("查询成功", course) : Result.error("查询失败");
    }

    /**
     * 修改课程
     *
     * @param course 课程信息
     * @return 修改结果
     */
    @PutMapping
    public Result update(@RequestBody Course course) {
        log.info("修改课程, 参数: {}", course);

        int update = courseService.update(course);
        return update > 0 ? Result.ok("修改成功", course) : Result.error("修改失败");
    }

    /**
     * 查询所有课程列表
     *
     * @return 课程列表
     */
    @GetMapping("/list")
    public Result all() {
        log.info("查询所有课程列表");

        List<Course> courses = courseService.all();
        return courses != null ? Result.ok("查询成功", courses) : Result.error("查询失败");
    }

    /**
     * 根据科目查询课程
     *
     * @param subject 科目
     * @return 课程
     */
    @GetMapping("/subject/{subject}")
    public Result findBySubject(@PathVariable("subject") Integer subject) {
        log.info("根据科目查询课程, 参数: {}", subject);

        List<Course> courses = courseService.findBySubject(subject);
        return courses != null ? Result.ok("查询成功", courses) : Result.error("查询失败");
    }
}
