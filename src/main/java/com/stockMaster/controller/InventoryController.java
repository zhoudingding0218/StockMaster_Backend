package com.stockMaster.controller;

import com.github.pagehelper.Page;
import com.stockMaster.common.PageResult;
import com.stockMaster.common.R;
import com.stockMaster.dto.InventoryQuery;
import com.stockMaster.dto.InventoryTransactionDto;
import com.stockMaster.dto.InventoryTransactionQuery;
import com.stockMaster.entity.Inventory;
import com.stockMaster.service.InventoryService;
import com.stockMaster.vo.InventoryVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventory")
@Slf4j
@Api(tags = "库存管理")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    // get inventory list
    @GetMapping("/list")
    @ApiOperation(value = "库存列表")
    public R<PageResult> getInventoryList(InventoryQuery inventoryQuery) {
        PageResult pageInfo = inventoryService.getInventoryList(inventoryQuery);
        return R.success(pageInfo);
    }

    // get inventory information depend on inventoryId
    @GetMapping("/{inventoryId}")
    @ApiOperation(value = "库存详情")
    public R<Inventory> getInventoryInfo(@PathVariable Long inventoryId) {
        Inventory inventory = inventoryService.getById(inventoryId);
        return R.success(inventory);
    }

    // save transaction record
    @PostMapping()
    @ApiOperation(value = "添加库存交易记录")
    public R<String> saveTransaction(@RequestBody InventoryTransactionDto inventoryTransactionDto) {
        inventoryService.saveTransaction(inventoryTransactionDto);
        return R.success("Inventory transaction records saved successfully");
    }

    // get the list of inventory transaction
    @GetMapping("/transaction/list")
    @ApiOperation(value = "库存交易列表")
    public R<PageResult> getTransactionList(InventoryTransactionQuery inventoryTransactionDto) {
        PageResult pageResult =  inventoryService.getTransactionList(inventoryTransactionDto);
        return R.success(pageResult);
    }

    // get inventory information depend on sku_code
    @GetMapping("/skuCode/{skuCode}")
    @ApiOperation(value = "根据产品编码获取库存")
    public R<Inventory> getInventoryBySkuCode(@PathVariable String skuCode) {
        Inventory inventory = inventoryService.getBySkuCode(skuCode);
        return R.success(inventory);
    }
}
