package com.minishop.order.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.minishop.cart.entity.Cart;
import com.minishop.cart.mapper.CartMapper;
import com.minishop.common.result.Result;
import com.minishop.order.entity.Order;
import com.minishop.order.entity.OrderItem;
import com.minishop.order.mapper.OrderItemMapper;
import com.minishop.order.mapper.OrderMapper;
import com.minishop.order.service.OrderService;
import com.minishop.cart.entity.Product;
import com.minishop.cart.mapper.ProductMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

@Service
public class OrderServiceImpl extends ServiceImpl<OrderMapper, Order> implements OrderService {

    @Autowired
    private OrderItemMapper orderItemMapper;
    @Autowired
    private CartMapper cartMapper;
    @Autowired
    private ProductMapper productMapper;

    // 生成唯一订单号
    private String generateOrderNo(){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
        String dateStr = LocalDateTime.now().format(formatter);
        String uuid = UUID.randomUUID().toString().replace("-","").substring(0,6);
        return dateStr + uuid;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Result<?> createOrder(Long userId, Long addressId) {
        // 1.查询用户购物车所有商品
        LambdaQueryWrapper<Cart> cartWrapper = new LambdaQueryWrapper<>();
        cartWrapper.eq(Cart::getUserId, userId);
        List<Cart> cartList = cartMapper.selectList(cartWrapper);
        if(cartList.isEmpty()){
            return Result.fail("购物车为空，无法下单");
        }

        // 2.生成订单号
        String orderNo = generateOrderNo();
        BigDecimal totalAmount = new BigDecimal("0.00");

        // 3.创建订单主记录
        Order order = new Order();
        order.setOrderNo(orderNo);
        order.setUserId(userId);
        order.setStatus(0); // 待付款
        // 简化：先固定收货信息，后面再接地址表
        order.setReceiverName("测试收货人");
        order.setReceiverPhone("13800138000");
        order.setReceiverAddress("测试默认地址");
        save(order);

        // 4.生成订单项、累加总金额
        for(Cart cart : cartList){
            Product product = productMapper.selectById(cart.getProductId());
            if(product == null){
                continue;
            }
            // 订单项
            OrderItem item = new OrderItem();
            item.setOrderNo(orderNo);
            item.setProductId(product.getId());
            item.setProductName(product.getName());
            item.setProductPic(product.getPic());
            item.setProductPrice(product.getPrice());
            item.setCount(cart.getCount());
            BigDecimal sub = product.getPrice().multiply(new BigDecimal(cart.getCount()));
            item.setSubAmount(sub);
            orderItemMapper.insert(item);

            // 累加总金额
            totalAmount = totalAmount.add(sub);
        }

        // 5.更新订单总金额、实付金额
        order.setTotalAmount(totalAmount);
        order.setPayAmount(totalAmount);
        updateById(order);

        // 6.清空当前用户购物车
        cartMapper.delete(cartWrapper);

        return Result.success("下单成功，订单号：" + orderNo);
    }

    @Override
    public Result<?> listOrder(Long userId) {
        LambdaQueryWrapper<Order> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Order::getUserId, userId).orderByDesc(Order::getCreateTime);
        List<Order> orderList = list(wrapper);
        return Result.success(orderList);
    }
}