package com.stockMaster.dto;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class SalesOrderQuery implements Serializable {

    private int page;

    private int pageSize;

    private Long orderId;

    private Integer customer;

    private String startTime;

    private String endTime;

    private Integer status;

}
