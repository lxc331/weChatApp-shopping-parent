package com.marvel.courseware.controller;

import com.marvel.courseware.common.Result;
import com.marvel.courseware.service.CoursewareService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("courseware")
public class CoursewareController {

    @Autowired
    private CoursewareService coursewareService;

    // 分页查询课程ware
    @GetMapping("/list")
    public Result listCourseWare(@RequestParam Integer start) {
        return coursewareService.list(start);
    }

    // 查询轮播图
    @GetMapping("/getCarousel")
    public Result getCarousel() {
        return coursewareService.getCarousel();
    }
}
