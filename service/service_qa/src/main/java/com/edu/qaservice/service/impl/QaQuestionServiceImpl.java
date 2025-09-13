package com.edu.qaservice.service.impl;

import com.edu.qaservice.entity.QaQuestion;
import com.edu.qaservice.mapper.QaQuestionMapper;
import com.edu.qaservice.service.QaQuestionService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 问题 服务实现类
 * </p>
 *
 * @author testjava
 * @since 2022-05-07
 */
@Service
public class QaQuestionServiceImpl extends ServiceImpl<QaQuestionMapper, QaQuestion> implements QaQuestionService {

}
