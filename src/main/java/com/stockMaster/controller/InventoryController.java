package com.stockMaster.controller;

import com.stockMaster.common.PageResult;
import com.stockMaster.common.R;
import com.stockMaster.dto.InventoryQuery;
import com.stockMaster.service.InventoryService;
import com.stockMaster.vo.InventoryVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

    @PostMapping()
    public R<String> saveTransaction(@RequestMapping )
}
