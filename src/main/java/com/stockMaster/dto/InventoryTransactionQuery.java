package com.stockMaster.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class InventoryTransactionQuery implements Serializable {

    private int page;

    private int pageSize;

    private String type;

    private Long operator;

    private Long inventoryId;

}
