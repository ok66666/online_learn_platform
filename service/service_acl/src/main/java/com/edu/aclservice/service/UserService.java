package com.edu.aclservice.service;

import com.edu.aclservice.entity.User;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.Map;

/**
 * <p>
 * 用户表 服务类
 * </p>
 *
 * @author testjava
 *
 */
public interface UserService extends IService<User> {

    // 从数据库中取出用户信息
    User selectByUsername(String username);

    Map<String, Object> findUserByUserId(String userId);
}
