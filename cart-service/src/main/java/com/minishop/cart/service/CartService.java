package com.minishop.cart.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.minishop.cart.entity.Cart;
import com.minishop.common.result.Result;
import java.util.List;

public interface CartService extends IService<Cart> {
    // 根据用户id查购物车
    Result<List<Cart>> getCartByUserId(Long userId);
    // 添加购物车
    Result<?> addCart(Long userId, Long productId, Integer count);
}