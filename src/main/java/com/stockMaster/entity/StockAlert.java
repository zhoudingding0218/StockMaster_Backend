package com.stockMaster.entity;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class StockAlert implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private String skuCode;

    private Integer currentStock;

    private Integer predictedDailySales;

    private Integer daysLeft;

    private String riskLevel;

    private LocalDateTime createTime;

}
