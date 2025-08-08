package com.stockMaster.entity;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class SalesOrderDetail implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private Long salesOrderId;

    private Long productId;

    private String productType;

    private String skuCode;

    private Integer quantity;

    private BigDecimal price;

    private LocalDateTime createTime;

}
