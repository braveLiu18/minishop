package com.minishop.order.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class OrderItem {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String orderNo;
    private Long productId;
    private String productName;
    private String productPic;
    private BigDecimal productPrice;
    private Integer count;
    private BigDecimal subAmount;
    private LocalDateTime createTime;
}