package com.stockMaster.service;

import com.stockMaster.common.PageResult;
import com.stockMaster.dto.InventoryQuery;

public interface InventoryService {

    PageResult getInventoryList(InventoryQuery inventoryQuery);
}
