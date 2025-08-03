package com.stockMaster.vo;

import com.stockMaster.entity.Product;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductVo extends Product implements Serializable {

    private Integer num;

    private BigDecimal totalAmount;

}
