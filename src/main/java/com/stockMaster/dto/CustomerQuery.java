package com.stockMaster.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class CustomerQuery implements Serializable {

    private int page;

    private int pageSize;

    private String name;

}
