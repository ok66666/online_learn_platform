package com.edu.eduservice.service;

import com.edu.eduservice.entity.EduVideo;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 课程视频 服务类
 * </p>
 *
 * @author testjava
 * @since 2022-02-16
 */
public interface EduVideoService extends IService<EduVideo> {


    //1 根据课程id删除小节
    void removeVideoByCourseId(String courseId);
}
