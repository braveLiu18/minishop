package com.minishop.user.service;

import com.minishop.common.result.Result;

public interface UserService {
    // 注册
    Result<?> register(String username, String password);
    // 登录
    Result<?> login(String username, String password);
}