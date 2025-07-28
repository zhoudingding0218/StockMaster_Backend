package com.stockMaster.entity;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class Inventory implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private String skuCode;

    private Integer stock;

}
