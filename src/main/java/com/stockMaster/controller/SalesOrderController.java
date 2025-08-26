package com.stockMaster.controller;

import com.stockMaster.common.PageResult;
import com.stockMaster.common.R;
import com.stockMaster.dto.SalesOrderDto;
import com.stockMaster.dto.SalesOrderQuery;
import com.stockMaster.service.SalesOrderService;
import com.stockMaster.vo.SalesOrderVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
@Slf4j
public class SalesOrderController {

    @Autowired
    private SalesOrderService salesOrderService;

    // save sales order
    @PostMapping()
    public R<String> save(@RequestBody SalesOrderDto salesOrderDto) {
        salesOrderService.save(salesOrderDto);
        return R.success("Sales Order added successfully");
    }

    // get sales order list
    @GetMapping("/list")
    public R<PageResult> getSalesOrderList(SalesOrderQuery salesOrderQuery){
        PageResult list = salesOrderService.getSalesOrderList(salesOrderQuery);
        return R.success(list);
    }

    // get the sales order information depend on orderId
    @GetMapping("/{orderId}")
    public R<SalesOrderVo> getSalesOrderInfo(@PathVariable Long orderId){
        SalesOrderVo salesOrder = salesOrderService.getSalesOrderInfo(orderId);
        return R.success(salesOrder);
    }

    // update sales order status
    @PutMapping("/status/{status}")
    public R<String> updateStatus(@PathVariable Integer status,Long id){
        salesOrderService.updateStatus(status,id);
        return R.success("Sales Order status updated successfully");
    }



}
