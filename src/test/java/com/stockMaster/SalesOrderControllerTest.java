package com.stockMaster;

import com.stockMaster.common.PageResult;
import com.stockMaster.common.R;
import com.stockMaster.controller.SalesOrderController;
import com.stockMaster.dto.SalesOrderDto;
import com.stockMaster.dto.SalesOrderQuery;
import com.stockMaster.entity.SalesOrder;
import com.stockMaster.service.SalesOrderService;
import com.stockMaster.vo.SalesOrderVo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

public class SalesOrderControllerTest {
    @Mock
    private SalesOrderService salesOrderService;

    @InjectMocks
    private SalesOrderController salesOrderController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testSaveSalesOrder() {
        SalesOrderDto salesOrderDto = new SalesOrderDto();
        R<String> result = salesOrderController.save(salesOrderDto);
        assertEquals("Sales Order added successfully", result.getData());
    }

    @Test
    void testGetSalesOrderList() {
        SalesOrderQuery salesOrderQuery = new SalesOrderQuery();
        PageResult pageResult = new PageResult();
        when(salesOrderService.getSalesOrderList(salesOrderQuery)).thenReturn(pageResult);
        R<PageResult> result = salesOrderController.getSalesOrderList(salesOrderQuery);
        assertEquals(pageResult, result.getData());
    }

    @Test
    void testGetSalesOrderInfo() {
        SalesOrderVo salesOrderVo = new SalesOrderVo();
        salesOrderVo.setId(1L);
        when(salesOrderService.getSalesOrderInfo(salesOrderVo.getId())).thenReturn(salesOrderVo);
        R<SalesOrderVo> result = salesOrderController.getSalesOrderInfo(salesOrderVo.getId());
        assertEquals(salesOrderVo, result.getData());
    }

    @Test
    void testUpdateStatus() {
        SalesOrder salesOrder = new SalesOrder();
        salesOrder.setId(1L);
        R<String> result = salesOrderController.updateStatus(0,salesOrder.getId());
        assertEquals("Sales Order status updated successfully", result.getData());
    }
}
