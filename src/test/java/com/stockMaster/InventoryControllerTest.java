package com.stockMaster;

import com.stockMaster.common.PageResult;
import com.stockMaster.common.R;
import com.stockMaster.controller.InventoryController;
import com.stockMaster.dto.InventoryQuery;
import com.stockMaster.dto.InventoryTransactionDto;
import com.stockMaster.dto.InventoryTransactionQuery;
import com.stockMaster.entity.Inventory;
import com.stockMaster.service.InventoryService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

public class InventoryControllerTest {
    @Mock
    private InventoryService inventoryService;

    @InjectMocks
    private InventoryController inventoryController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetInventoryList() {
        InventoryQuery inventoryQuery = new InventoryQuery();
        PageResult pageInfo = new PageResult();
        when(inventoryService.getInventoryList(inventoryQuery)).thenReturn(pageInfo);
        R<PageResult> result = inventoryController.getInventoryList(inventoryQuery);
        assertEquals(pageInfo, result.getData());
    }

    @Test
    void testGetInventoryInfo() {
        Inventory inventory = new Inventory();
        when(inventoryService.getById(1L)).thenReturn(inventory);
        R<Inventory> result = inventoryController.getInventoryInfo(1L);
        assertEquals(inventory, result.getData());
    }

    @Test
    void testSaveTransaction() {
        InventoryTransactionDto inventoryTransaction = InventoryTransactionDto.builder().inventoryId(1L).build();
        R<String> result = inventoryController.saveTransaction(inventoryTransaction);
        assertEquals("Inventory transaction records saved successfully", result.getData());
    }

    @Test
    void testGetTransactionList() {
        InventoryTransactionQuery inventoryTransactionQuery = new InventoryTransactionQuery();
        PageResult pageResult = new PageResult();
        when(inventoryService.getTransactionList(inventoryTransactionQuery)).thenReturn(pageResult);
        R<PageResult> result = inventoryController.getTransactionList(inventoryTransactionQuery);
        assertEquals(pageResult, result.getData());
    }

    @Test
    void testGetInventoryBySkuCode() {
        String sku_code = "t-shirt-yellow-s";
        Inventory inventory = new Inventory();
        inventory.setSkuCode(sku_code);
        when(inventoryService.getBySkuCode(sku_code)).thenReturn(inventory);
        R<Inventory> result = inventoryController.getInventoryBySkuCode(sku_code);
        assertEquals(inventory, result.getData());
    }
}
