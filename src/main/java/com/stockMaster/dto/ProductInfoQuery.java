package com.stockMaster.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class ProductInfoQuery implements Serializable {

    private String type;

    private String number;

    private String color;

    private String size;

}
