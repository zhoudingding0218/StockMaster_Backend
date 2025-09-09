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
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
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
@Api(tags = "数据分析")
public class DataAnalyticsController {

    @Autowired
    private DataAnalyticsService dataAnalyticsService;

    // get top-selling rank
    @GetMapping("/topSellingRank")
    @ApiOperation(value = "销量排行榜")
    public R<List<TopSellingVo>> getTopSellingRank(DateDto dateDto){
        List<TopSellingVo> list = dataAnalyticsService.getTopSellingRank(dateDto);
        return R.success(list);
    }

    // get overview data
    @GetMapping("/overview/{date}")
    @ApiOperation(value = "概览数据")
    public R<OverviewVo> overview(@PathVariable String date){
        OverviewVo report = dataAnalyticsService.overview(date);
        return R.success(report);
    }

    // get sales trend
    @GetMapping("/salesTrend")
    @ApiOperation(value = "销售趋势图")
    public R<SalesTrendVo> getSalesTrend(SalesTrendQuery salesTrendQuery) {
        SalesTrendVo salesTrendVo = dataAnalyticsService.getSalesTrend(salesTrendQuery);
        return R.success(salesTrendVo);
    }

    // get sales forecast data
    @GetMapping("/salesForecast")
    @ApiOperation(value = "销售预测")
    public R<SalesTrendVo> getSalesForecast(SalesForecastQuery salesForecastQuery) {
        SalesTrendVo salesTrendVo = dataAnalyticsService.getSalesForecast(salesForecastQuery);
        return R.success(salesTrendVo);
    }

    // get inventory alert
    @GetMapping("/inventoryAlert")
    @ApiOperation(value = "库存预警")
    public R<List<InventoryAlertVo>> getInventoryAlert() {
        List<InventoryAlertVo> inventoryAlert = dataAnalyticsService.getInventoryAlert();
        return R.success(inventoryAlert);
    }

    // send email to receiver
    @GetMapping("/sendEmail")
    @ApiOperation(value = "发送库存预警邮件")
    public R<String> sendInventoryAlert() {
        dataAnalyticsService.sendInventoryAlert();
        return R.success("send email successfully!");
    }

}
