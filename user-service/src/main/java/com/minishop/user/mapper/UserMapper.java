package com.minishop.user.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import com.minishop.user.entity.User;
import org.apache.ibatis.annotations.Param;

public interface UserMapper extends BaseMapper<User> {
    // 根据用户名查询
    User selectByUsername(@Param("username") String username);
}