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
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventory")
@Slf4j
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    @GetMapping("/list")
    public R<PageResult> getInventoryList(InventoryQuery inventoryQuery) {
        PageResult pageInfo = inventoryService.getInventoryList(inventoryQuery);
        return R.success(pageInfo);
    }

    @GetMapping("/{inventoryId}")
    public R<Inventory> getInventoryInfo(@PathVariable Long inventoryId) {
        Inventory inventory = inventoryService.getById(inventoryId);
        return R.success(inventory);
    }

    @PostMapping()
    public R<String> saveTransaction(@RequestBody InventoryTransactionDto inventoryTransactionDto) {
        inventoryService.saveTransaction(inventoryTransactionDto);
        return R.success("库存交易记录保存成功");
    }

    @GetMapping("/transaction/list")
    public R<PageResult> getTransactionList(InventoryTransactionQuery inventoryTransactionDto) {
        PageResult pageResult =  inventoryService.getTransactionList(inventoryTransactionDto);
        return R.success(pageResult);
    }

    @GetMapping("/skuCode/{skuCode}")
    public R<Inventory> getInventoryBySkuCode(@PathVariable String skuCode) {
        Inventory inventory = inventoryService.getBySkuCode(skuCode);
        return R.success(inventory);
    }
}
