package com.marvel.courseware.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.marvel.courseware.common.Result;
import com.marvel.courseware.mapper.CoursewareMapper;
import com.marvel.courseware.pojo.Courseware;
import com.marvel.courseware.common.CommonPage;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CoursewareService {

    @Resource
    private CoursewareMapper coursewareMapper;

    // 分页查询课程ware
    public Result list(Integer start) {
        IPage<Courseware> page = new Page<>(start, 10);
        IPage<Courseware> coursewareIPage = coursewareMapper.selectPage(page, null);
        List<Courseware> collect = coursewareIPage.getRecords().stream().peek(x -> x.setUrl(null)).collect(Collectors.toList());
        coursewareIPage.setRecords(collect);
        return Result.SUCCESS(CommonPage.restPage(coursewareIPage));
    }

    // 查询轮播图
    public Result getCarousel() {
        LambdaQueryWrapper<Courseware> queryWrapper = Wrappers.<Courseware>lambdaQuery().gt(Courseware::getIsCarousel, 0).orderByAsc(Courseware::getIsCarousel);
        queryWrapper.select(Courseware::getId,Courseware::getCarouselUrl);
        List<Courseware> coursewareList = coursewareMapper.selectList(queryWrapper);
        return Result.SUCCESS(coursewareList);
    }
}
