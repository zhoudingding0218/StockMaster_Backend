package com.stockMaster.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class SalesForecastQuery implements Serializable {

    private String forecastBy;

    private String type;

    private String forecastPeriod;

    private String date;

}
