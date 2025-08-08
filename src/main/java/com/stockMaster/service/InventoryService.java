package com.stockMaster.service;

import com.stockMaster.common.PageResult;
import com.stockMaster.dto.InventoryQuery;
import com.stockMaster.dto.InventoryTransactionDto;
import com.stockMaster.dto.InventoryTransactionQuery;
import com.stockMaster.entity.Inventory;

public interface InventoryService {

    PageResult getInventoryList(InventoryQuery inventoryQuery);

    Inventory getById(Long inventoryId);

    void saveTransaction(InventoryTransactionDto inventoryTransactionDto);

    PageResult getTransactionList(InventoryTransactionQuery inventoryTransactionQuery);

    Inventory getBySkuCode(String skuCode);
}
