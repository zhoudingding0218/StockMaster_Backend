package com.stockMaster.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class SalesTrendQuery implements Serializable {

    private String salesTrendPeriod;

    private String salesTrendMetric;

    private Integer year;

}
