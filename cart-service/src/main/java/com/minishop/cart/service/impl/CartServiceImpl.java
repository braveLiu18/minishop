package com.minishop.cart.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.minishop.cart.entity.Cart;
import com.minishop.cart.mapper.CartMapper;
import com.minishop.cart.service.CartService;
import com.minishop.common.result.Result;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CartServiceImpl extends ServiceImpl<CartMapper, Cart> implements CartService {

    @Override
    public Result<List<Cart>> getCartByUserId(Long userId) {
        LambdaQueryWrapper<Cart> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Cart::getUserId, userId);
        List<Cart> list = list(wrapper);
        return Result.success(list);
    }

    @Override
    public Result<?> addCart(Long userId, Long productId, Integer count) {
        LambdaQueryWrapper<Cart> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Cart::getUserId, userId)
                .eq(Cart::getProductId, productId);
        Cart cart = getOne(wrapper);

        if (cart != null) {
            // 已有商品，数量累加
            cart.setCount(cart.getCount() + count);
            updateById(cart);
        } else {
            // 新增购物车记录
            Cart newCart = new Cart();
            newCart.setUserId(userId);
            newCart.setProductId(productId);
            newCart.setCount(count);
            save(newCart);
        }
        return Result.success("加入购物车成功");
    }
}