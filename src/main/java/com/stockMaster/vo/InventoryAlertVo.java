package com.stockMaster.vo;

import com.stockMaster.entity.Product;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InventoryAlertVo implements Serializable {

    private String skuCode;

    private Integer currentStock;

    private Integer predictedSales;

    private Integer gap;

}
