package com.minishop.user.service.impl;

import com.minishop.common.result.Result;

import com.minishop.user.entity.User;
import com.minishop.user.mapper.UserMapper;
import com.minishop.user.service.UserService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;


@Service
public class UserServiceImpl implements UserService {

    @Resource
    private UserMapper userMapper;

    @Override
    public Result<?> register(String username, String password) {
        // 判用户名是否已存在
        User oldUser = userMapper.selectByUsername(username);
        if (oldUser != null) {
            return Result.fail("用户名已存在");
        }
        // MD5加密密码
        String md5Pwd = DigestUtils.md5DigestAsHex(password.getBytes());
        User user = new User();
        user.setUsername(username);
        user.setPassword(md5Pwd);
        userMapper.insert(user);
        return Result.success("注册成功");
    }

    @Override
    public Result<?> login(String username, String password) {
        User user = userMapper.selectByUsername(username);
        if (user == null) {
            return Result.fail("用户名不存在");
        }
        String md5Pwd = DigestUtils.md5DigestAsHex(password.getBytes());
        if (!md5Pwd.equals(user.getPassword())) {
            return Result.fail("密码错误");
        }
        return Result.success("登录成功");
    }
}