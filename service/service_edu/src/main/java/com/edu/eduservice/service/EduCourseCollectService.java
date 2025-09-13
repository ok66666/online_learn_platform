package com.edu.eduservice.service;

import com.edu.eduservice.entity.EduCourse;
import com.edu.eduservice.entity.EduCourseCollect;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 * 课程收藏 服务类
 * </p>
 *
 * @author testjava
 * @since 2022-05-13
 */
public interface EduCourseCollectService extends IService<EduCourseCollect> {

    List<EduCourse> getCourseList(String memberIdByJwtToken);
}
