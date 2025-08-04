package com.stockMaster.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OverviewVo implements Serializable {

    private Integer orders;

    private Integer sales;

    private Integer lowStockItems;

    private Integer pendingOrders;

    private Integer canceledOrders;

    private Integer completedOrders;

    private Map<String,Object> salesTrend;

    private List topSellingRank;

}
