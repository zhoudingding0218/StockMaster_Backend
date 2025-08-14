package com.stockMaster;

import com.stockMaster.dto.DateDto;
import com.stockMaster.entity.*;
import com.stockMaster.mapper.*;
import com.stockMaster.vo.*;
import com.stockMaster.mapper.DataAnalyticsMapper;
import com.stockMaster.service.impl.DataAnalyticsServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class DataAnalyticsServiceTest {

    @InjectMocks
    private DataAnalyticsServiceImpl dataAnalyticsService;

    @Mock
    private DataAnalyticsMapper dataAnalyticsMapper;

    @Mock
    private InventoryMapper inventoryMapper;

    private DateDto dateDto;


    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        dateDto = new DateDto();
        dateDto.setStart("2025-08-01");
        dateDto.setEnd("2025-08-07");
    }

    @Test
    void testGetTopSellingRank() {
        TopSellingVo vo1 = new TopSellingVo();
        vo1.setSkuCode("SKU1");

        TopSellingVo vo2 = new TopSellingVo();
        vo2.setSkuCode("SKU2");

        when(dataAnalyticsMapper.getTopSellingRank(dateDto)).thenReturn(Arrays.asList(vo1, vo2));

        List<TopSellingVo> result = dataAnalyticsService.getTopSellingRank(dateDto);

        assertEquals(2, result.size());
        assertEquals(1, result.get(0).getRank());
        assertEquals(2, result.get(1).getRank());
        verify(dataAnalyticsMapper, times(1)).getTopSellingRank(dateDto);
    }

    @Test
    void testGetInventoryAlert() {
        Inventory inv = new Inventory();
        inv.setSkuCode("SKU123");
        inv.setStock(5);

        when(inventoryMapper.getAllInventory()).thenReturn(Collections.singletonList(inv));

        when(dataAnalyticsMapper.getPredictedSales(anyString(), anyString(), anyString())).thenReturn(10);

        List<InventoryAlertVo> result = dataAnalyticsService.getInventoryAlert();

        assertEquals(1, result.size());
        assertEquals("SKU123", result.get(0).getSkuCode());
        assertTrue(result.get(0).getGap() < 0);
        verify(inventoryMapper, times(1)).getAllInventory();
    }

    @Test
    void testOverview() {
        String today = LocalDate.now().toString();

        when(dataAnalyticsMapper.getOrders(today)).thenReturn(5);
        when(dataAnalyticsMapper.getSales(today)).thenReturn(20);
        when(dataAnalyticsMapper.getPendingOrders(today)).thenReturn(3);
        when(dataAnalyticsMapper.getCanceledOrders(today)).thenReturn(1);
        when(dataAnalyticsMapper.getCompletedOrders(today)).thenReturn(16);
        when(dataAnalyticsMapper.getSalesAmount(anyString())).thenReturn(BigDecimal.valueOf(100));
        when(inventoryMapper.getAllInventory()).thenReturn(Collections.emptyList());
        when(dataAnalyticsMapper.getTopSellingRank(any())).thenReturn(Collections.emptyList());

        OverviewVo vo = dataAnalyticsService.overview(today);

        assertNotNull(vo);
        assertEquals(5, vo.getOrders());
        assertEquals(20, vo.getSales());
        assertEquals(3, vo.getPendingOrders());
        assertEquals(1, vo.getCanceledOrders());
        assertEquals(16, vo.getCompletedOrders());
        verify(dataAnalyticsMapper, atLeastOnce()).getSales(anyString());
    }



}
