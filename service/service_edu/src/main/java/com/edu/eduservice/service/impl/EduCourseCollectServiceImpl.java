package com.edu.eduservice.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.edu.eduservice.entity.EduCourse;
import com.edu.eduservice.entity.EduCourseCollect;
import com.edu.eduservice.mapper.EduCourseCollectMapper;
import com.edu.eduservice.service.EduCourseCollectService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.edu.eduservice.service.EduCourseService;
import lombok.val;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 课程收藏 服务实现类
 * </p>
 *
 * @author testjava
 * @since 2022-05-13
 */
@Service
public class EduCourseCollectServiceImpl extends ServiceImpl<EduCourseCollectMapper, EduCourseCollect> implements EduCourseCollectService {
    @Autowired
    private EduCourseCollectService eduCourseCollectService;

    @Autowired
    private EduCourseService eduCourseService;
    @Override
    public List<EduCourse> getCourseList(String memberId) {
        QueryWrapper<EduCourseCollect> wrapper = new QueryWrapper<>();
        wrapper.eq("member_id",memberId);
        wrapper.select("course_id");
        List<EduCourseCollect> list = eduCourseCollectService.list(wrapper);
        List<EduCourse> courseList = new ArrayList<>();
        for (int m = 0; m < list.size(); m++){
            EduCourseCollect oneCollect = list.get(m);
            String courseId = oneCollect.getCourseId();
            EduCourse course = eduCourseService.getById(courseId);
            courseList.add(course);
        }
        return courseList;
    }
}
