package com.minishop.order.controller;

import com.minishop.common.result.Result;
import com.minishop.order.service.OrderService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;


@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    // 购物车下单
    @GetMapping("/create")
    public Result<?> create(@RequestParam Long userId){
        // 暂时简化，不传地址id，代码里写死
        return orderService.createOrder(userId, 1L);
    }

    // 查询我的订单
    @GetMapping("/list")
    public Result<?> list(@RequestParam Long userId){
        return orderService.listOrder(userId);
    }
}