package com.edu.eduservice.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.edu.commonutils.JwtUtils;
import com.edu.commonutils.R;
import com.edu.eduservice.entity.EduCourse;
import com.edu.eduservice.entity.EduCourseCollect;
import com.edu.eduservice.entity.EduTeacher;
import com.edu.eduservice.service.EduCourseCollectService;
import com.edu.servicebase.exceptionhandler.XueyuanException;
import lombok.val;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * <p>
 * 课程收藏 前端控制器
 * </p>
 *
 * @author testjava
 * @since 2022-05-13
 */
@RestController
@RequestMapping("/eduservice/educoursecollect")
public class EduCourseCollectController {
              @Autowired
              private EduCourseCollectService eduCourseCollectService;
    @GetMapping("getUserCollect")
    public R getListCollect(HttpServletRequest request) {
        List<EduCourse> list =eduCourseCollectService.getCourseList(JwtUtils.getMemberIdByJwtToken(request));
        return R.ok().data("data",list);
    }

    @PostMapping("saveCollect/{courseId}")
    public  R saveCourseCollect(@PathVariable String courseId ,HttpServletRequest request){
        EduCourseCollect eduCourseCollect = new EduCourseCollect();
        eduCourseCollect.setCourseId(courseId);
        eduCourseCollect.setMemberId(JwtUtils.getMemberIdByJwtToken(request));
        eduCourseCollectService.save(eduCourseCollect);
        return R.ok();
    }
}

