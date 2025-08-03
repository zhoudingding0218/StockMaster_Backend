package com.stockMaster.dto;

import com.stockMaster.entity.Product;
import lombok.Data;

import java.io.Serializable;

@Data
public class ProductDto extends Product implements Serializable {

    private Integer quantity;

}
