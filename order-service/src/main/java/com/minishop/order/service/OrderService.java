package com.minishop.order.service;

import com.minishop.common.result.Result;
import com.minishop.order.entity.Order;
import com.baomidou.mybatisplus.extension.service.IService;

public interface OrderService extends IService<Order> {
    // 从购物车下单
    Result<?> createOrder(Long userId, Long addressId);
    // 查询用户订单列表
    Result<?> listOrder(Long userId);
}