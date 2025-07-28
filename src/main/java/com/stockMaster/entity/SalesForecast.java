package com.stockMaster.entity;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

@Data
public class SalesForecast implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private Date date;

    private String period;

    private String type;

    private String skuCode;

    private Integer salesVolume;

    private LocalDateTime createTime;

}
