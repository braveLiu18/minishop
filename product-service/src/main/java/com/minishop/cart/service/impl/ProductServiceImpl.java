package com.minishop.cart.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.minishop.common.result.Result;
import com.minishop.cart.entity.Product;
import com.minishop.cart.mapper.ProductMapper;
import com.minishop.cart.service.ProductService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductServiceImpl extends ServiceImpl<ProductMapper, Product> implements ProductService {

    @Override
    public Result<List<Product>> listOnlineProduct() {
        LambdaQueryWrapper<Product> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Product::getStatus, 1);
        List<Product> list = list(wrapper);
        return Result.success(list);
    }
}