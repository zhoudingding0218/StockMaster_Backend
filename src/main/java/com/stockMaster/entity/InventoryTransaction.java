package com.stockMaster.entity;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class InventoryTransaction implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private Long inventoryId ;

    private String skuCode;

    private Integer type;

    private Integer stock;

    private Long salesOrderId ;

    private String remark;

    private LocalDateTime createTime;

    private Long createUser;

}
