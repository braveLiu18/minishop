package com.minishop.user.controller;

import com.minishop.common.result.Result;

import com.minishop.user.service.UserService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/user")
public class UserController {

    @Resource
    private UserService userService;

    @GetMapping("/register")
    public Result<?> register(@RequestParam("username") String username,
                              @RequestParam("password") String password) {
        return userService.register(username, password);
    }

    @GetMapping("/login")
    public Result<?> login(@RequestParam("username") String username,
                           @RequestParam("password") String password) {
        return userService.login(username, password);
    }
}