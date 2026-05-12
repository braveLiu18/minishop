package com.minishop.cart.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.minishop.common.result.Result;
import com.minishop.cart.entity.Product;
import java.util.List;

public interface ProductService extends IService<Product> {
    // 查询所有上架商品
    Result<List<Product>> listOnlineProduct();
}