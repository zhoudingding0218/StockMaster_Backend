package com.stockMaster;

import com.stockMaster.common.R;
import com.stockMaster.controller.DataAnalyticsController;
import com.stockMaster.dto.DateDto;
import com.stockMaster.dto.SalesForecastQuery;
import com.stockMaster.dto.SalesTrendQuery;
import com.stockMaster.service.DataAnalyticsService;
import com.stockMaster.vo.InventoryAlertVo;
import com.stockMaster.vo.OverviewVo;
import com.stockMaster.vo.SalesTrendVo;
import com.stockMaster.vo.TopSellingVo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

public class DataAnalyticsControllerTest {
    @Mock
    private DataAnalyticsService dataAnalyticsService;

    @InjectMocks
    private DataAnalyticsController dataAnalyticsController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetTopSellingRank() {
        DateDto dateDto = new DateDto();
        TopSellingVo topSellingVo = new TopSellingVo();
        List<TopSellingVo> rankList = new ArrayList<>();
        rankList.add(topSellingVo);
        when(dataAnalyticsService.getTopSellingRank(dateDto)).thenReturn(rankList);
        R<List<TopSellingVo>> result = dataAnalyticsController.getTopSellingRank(dateDto);
        assertEquals(rankList, result.getData());
    }

    @Test
    void testOverview() {
        OverviewVo report = new OverviewVo();
        when(dataAnalyticsService.overview("2025-07-01")).thenReturn(report);
        R<OverviewVo> result = dataAnalyticsController.overview("2025-07-01");
        assertEquals(report, result.getData());
    }

    @Test
    void testGetSalesTrend() {
        SalesTrendQuery salesTrendQuery = new SalesTrendQuery();
        SalesTrendVo salesTrendVo = new SalesTrendVo();
        when(dataAnalyticsService.getSalesTrend(salesTrendQuery)).thenReturn(salesTrendVo);
        R<SalesTrendVo> result = dataAnalyticsController.getSalesTrend(salesTrendQuery);
        assertEquals(salesTrendVo, result.getData());
    }

    @Test
    void testGetSalesForecast() {
        SalesForecastQuery salesForecastQuery = new SalesForecastQuery();
        SalesTrendVo salesTrendVo = new SalesTrendVo();
        when(dataAnalyticsService.getSalesForecast(salesForecastQuery)).thenReturn(salesTrendVo);
        R<SalesTrendVo> result = dataAnalyticsController.getSalesForecast(salesForecastQuery);
        assertEquals(salesTrendVo, result.getData());
    }

    @Test
    void testGetInventoryAlert() {
        List<InventoryAlertVo> inventoryAlert = new ArrayList<>();
        inventoryAlert.add(new InventoryAlertVo());
        when(dataAnalyticsService.getInventoryAlert()).thenReturn(inventoryAlert);
        R<List<InventoryAlertVo>> result = dataAnalyticsController.getInventoryAlert();
        assertEquals(inventoryAlert, result.getData());
    }
}
