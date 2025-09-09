package com.stockMaster.controller;

import com.stockMaster.common.PageResult;
import com.stockMaster.common.R;
import com.stockMaster.dto.SalesOrderDto;
import com.stockMaster.dto.SalesOrderQuery;
import com.stockMaster.service.SalesOrderService;
import com.stockMaster.vo.SalesOrderVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
@Slf4j
@Api(tags = "销售订单管理")
public class SalesOrderController {

    @Autowired
    private SalesOrderService salesOrderService;

    // save sales order
    @PostMapping()
    @ApiOperation("添加销售订单")
    public R<String> save(@RequestBody SalesOrderDto salesOrderDto) {
        salesOrderService.save(salesOrderDto);
        return R.success("Sales Order added successfully");
    }

    // get sales order list
    @GetMapping("/list")
    @ApiOperation("销售订单列表")
    public R<PageResult> getSalesOrderList(SalesOrderQuery salesOrderQuery){
        PageResult list = salesOrderService.getSalesOrderList(salesOrderQuery);
        return R.success(list);
    }

    // get the sales order information depend on orderId
    @GetMapping("/{orderId}")
    @ApiOperation("销售订单详情")
    public R<SalesOrderVo> getSalesOrderInfo(@PathVariable Long orderId){
        SalesOrderVo salesOrder = salesOrderService.getSalesOrderInfo(orderId);
        return R.success(salesOrder);
    }

    // update sales order status
    @PutMapping("/status/{status}")
    @ApiOperation("修改销售订单状态")
    public R<String> updateStatus(@PathVariable Integer status,Long id){
        salesOrderService.updateStatus(status,id);
        return R.success("Sales Order status updated successfully");
    }



}
