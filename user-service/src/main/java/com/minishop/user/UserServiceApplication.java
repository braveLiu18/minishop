package com.minishop.user;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.context.annotation.ComponentScan;

// 暂时关闭默认登录页
@SpringBootApplication(exclude = SecurityAutoConfiguration.class)
@MapperScan("com.minishop.user.mapper")
@ComponentScan("com.minishop.common.config")
public class UserServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(UserServiceApplication.class, args);
    }
}