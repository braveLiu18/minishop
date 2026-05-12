package com.minishop.cart.controller;

import com.minishop.cart.service.CartService;
import com.minishop.common.result.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    // 查询购物车
    @GetMapping("/list")
    public Result<?> list(@RequestParam Long userId) {
        return cartService.getCartByUserId(userId);
    }

    // 添加购物车
    @GetMapping("/add")
    public Result<?> add(@RequestParam Long userId,
                         @RequestParam Long productId,
                         @RequestParam Integer count) {
        return cartService.addCart(userId, productId, count);
    }
}