package com.stockMaster.entity;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

@Data
public class SalesOrder implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private Long customerId;

    private Integer status;

    private Integer quantity;

    private BigDecimal totalAmount;

    private LocalDateTime createTime;

    private Long createUser;

}
