package com.stockMaster.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class InventoryQuery implements Serializable {

    private int page;

    private int pageSize;

    private String productNumber;

    private String color;

    private Integer size;

}
