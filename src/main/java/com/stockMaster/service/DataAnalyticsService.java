package com.stockMaster.service;

import com.stockMaster.dto.DateDto;
import com.stockMaster.dto.SalesForecastQuery;
import com.stockMaster.dto.SalesTrendQuery;
import com.stockMaster.vo.InventoryAlertVo;
import com.stockMaster.vo.OverviewVo;
import com.stockMaster.vo.SalesTrendVo;
import com.stockMaster.vo.TopSellingVo;

import java.util.List;

public interface DataAnalyticsService {

    List<TopSellingVo> getTopSellingRank(DateDto dateDto);

    OverviewVo overview(String date);

    SalesTrendVo getSalesTrend(SalesTrendQuery salesTrendQuery);

    SalesTrendVo getSalesForecast(SalesForecastQuery salesForecastQuery);

    List<InventoryAlertVo> getInventoryAlert();

    void sendInventoryAlert();

}
