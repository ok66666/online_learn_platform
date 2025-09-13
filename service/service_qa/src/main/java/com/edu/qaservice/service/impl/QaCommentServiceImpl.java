package com.edu.qaservice.service.impl;

import com.edu.qaservice.entity.QaComment;
import com.edu.qaservice.mapper.QaCommentMapper;
import com.edu.qaservice.service.QaCommentService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 回答评论 服务实现类
 * </p>
 *
 * @author testjava
 * @since 2022-05-07
 */
@Service
public class QaCommentServiceImpl extends ServiceImpl<QaCommentMapper, QaComment> implements QaCommentService {

}
