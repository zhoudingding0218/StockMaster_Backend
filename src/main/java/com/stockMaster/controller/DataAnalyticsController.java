package com.stockMaster.controller;

import com.stockMaster.common.R;
import com.stockMaster.dto.DateDto;
import com.stockMaster.dto.SalesForecastQuery;
import com.stockMaster.dto.SalesTrendQuery;
import com.stockMaster.service.DataAnalyticsService;
import com.stockMaster.vo.InventoryAlertVo;
import com.stockMaster.vo.OverviewVo;
import com.stockMaster.vo.SalesTrendVo;
import com.stockMaster.vo.TopSellingVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/data")
@Slf4j
public class DataAnalyticsController {

    @Autowired
    private DataAnalyticsService dataAnalyticsService;

    // get top-selling rank
    @GetMapping("/topSellingRank")
    public R<List<TopSellingVo>> getTopSellingRank(DateDto dateDto){
        List<TopSellingVo> list = dataAnalyticsService.getTopSellingRank(dateDto);
        return R.success(list);
    }

    // get overview data
    @GetMapping("/overview/{date}")
    public R<OverviewVo> overview(@PathVariable String date){
        OverviewVo report = dataAnalyticsService.overview(date);
        return R.success(report);
    }

    // get sales trend
    @GetMapping("/salesTrend")
    public R<SalesTrendVo> getSalesTrend(SalesTrendQuery salesTrendQuery) {
        SalesTrendVo salesTrendVo = dataAnalyticsService.getSalesTrend(salesTrendQuery);
        return R.success(salesTrendVo);
    }

    // get sales forecast data
    @GetMapping("/salesForecast")
    public R<SalesTrendVo> getSalesForecast(SalesForecastQuery salesForecastQuery) {
        SalesTrendVo salesTrendVo = dataAnalyticsService.getSalesForecast(salesForecastQuery);
        return R.success(salesTrendVo);
    }

    // get inventory alert
    @GetMapping("/inventoryAlert")
    public R<List<InventoryAlertVo>> getInventoryAlert() {
        List<InventoryAlertVo> inventoryAlert = dataAnalyticsService.getInventoryAlert();
        return R.success(inventoryAlert);
    }

    // send email to receiver
    @GetMapping("/sendEmail")
    public R<String> sendInventoryAlert() {
        dataAnalyticsService.sendInventoryAlert();
        return R.success("send email successfully!");
    }

}
