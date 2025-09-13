package com.edu.aclservice.service.impl;

import com.edu.aclservice.entity.User;
import com.edu.aclservice.mapper.UserMapper;
import com.edu.aclservice.service.UserService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * <p>
 * 用户表 服务实现类
 * </p>
 *
 * @author testjava
 *
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Override
    public User selectByUsername(String username) {
        return baseMapper.selectOne(new QueryWrapper<User>().eq("username", username));
    }

    @Override
    public Map<String, Object> findUserByUserId(String userId) {
         User user=baseMapper.selectOne(new QueryWrapper<User>().eq("id",userId));
        Map<String, Object> userMap = new HashMap<>();
        userMap.put("user", user);
        return userMap;

    }
}
