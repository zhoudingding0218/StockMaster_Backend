package com.stockMaster;

import com.github.pagehelper.Page;
import com.stockMaster.common.BaseContext;
import com.stockMaster.common.PageResult;
import com.stockMaster.dto.InventoryQuery;
import com.stockMaster.dto.InventoryTransactionDto;
import com.stockMaster.dto.InventoryTransactionQuery;
import com.stockMaster.entity.Inventory;
import com.stockMaster.entity.InventoryTransaction;
import com.stockMaster.mapper.InventoryMapper;
import com.stockMaster.service.impl.InventoryServiceImpl;
import com.stockMaster.vo.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class InventoryServiceTest {

    @InjectMocks
    private InventoryServiceImpl inventoryService;

    @Mock
    private InventoryMapper inventoryMapper;

    private InventoryQuery inventoryQuery;
    private InventoryTransactionDto transactionDto;
    private Inventory inventory;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        inventoryQuery = new InventoryQuery();
        inventoryQuery.setPage(1);
        inventoryQuery.setPageSize(10);

        transactionDto = new InventoryTransactionDto();
        transactionDto.setInventoryId(1L);
        transactionDto.setNumber("123");
        transactionDto.setColor("Red");
        transactionDto.setSize("M");
        transactionDto.setStock(5);
        transactionDto.setType(0); // purchase receipt

        inventory = new Inventory();
        inventory.setId(1L);
        inventory.setStock(10);

        // simulate BaseContext.getCurrentId()
        BaseContext.setCurrentId(99L);
    }

    @Test
    void testGetInventoryList() {
        Page<InventoryVo> page = new Page<>();
        page.add(new InventoryVo());
        page.setTotal(1);

        when(inventoryMapper.pageQuery(inventoryQuery)).thenReturn(page);

        PageResult result = inventoryService.getInventoryList(inventoryQuery);

        assertEquals(1, result.getTotal());
        assertEquals(1, result.getRecords().size());
        verify(inventoryMapper, times(1)).pageQuery(inventoryQuery);
    }

    @Test
    void testGetById() {
        when(inventoryMapper.getById(1L)).thenReturn(inventory);

        Inventory result = inventoryService.getById(1L);

        assertNotNull(result);
        assertEquals(10, result.getStock());
        verify(inventoryMapper, times(1)).getById(1L);
    }

    @Test
    void testSaveTransaction_AddStock() {
        when(inventoryMapper.getById(1L)).thenReturn(inventory);

        inventoryService.saveTransaction(transactionDto);

        ArgumentCaptor<InventoryTransaction> txCaptor = ArgumentCaptor.forClass(InventoryTransaction.class);
        verify(inventoryMapper, times(1)).insertTransaction(txCaptor.capture());

        InventoryTransaction savedTx = txCaptor.getValue();
        assertEquals("123-Red-M", savedTx.getSkuCode());
        assertEquals(99L, savedTx.getCreateUser());

        ArgumentCaptor<Inventory> invCaptor = ArgumentCaptor.forClass(Inventory.class);
        verify(inventoryMapper, times(1)).update(invCaptor.capture());

        Inventory updatedInventory = invCaptor.getValue();
        assertEquals(15, updatedInventory.getStock()); // 加库存
    }

    @Test
    void testSaveTransaction_SubtractStock() {
        transactionDto.setType(4); // Sales Shipment
        when(inventoryMapper.getById(1L)).thenReturn(inventory);

        inventoryService.saveTransaction(transactionDto);

        ArgumentCaptor<Inventory> invCaptor = ArgumentCaptor.forClass(Inventory.class);
        verify(inventoryMapper, times(1)).update(invCaptor.capture());

        Inventory updatedInventory = invCaptor.getValue();
        assertEquals(5, updatedInventory.getStock()); // 减库存
    }

    @Test
    void testGetTransactionList() {
        InventoryTransactionQuery query = new InventoryTransactionQuery();
        query.setPage(1);
        query.setPageSize(10);

        Page<InventoryTransactionVo> page = new Page<>();
        page.add(new InventoryTransactionVo());
        page.setTotal(1);

        when(inventoryMapper.transactionPageQuery(query)).thenReturn(page);

        PageResult result = inventoryService.getTransactionList(query);

        assertEquals(1, result.getTotal());
        assertEquals(1, result.getRecords().size());
        verify(inventoryMapper, times(1)).transactionPageQuery(query);
    }

    @Test
    void testGetBySkuCode() {
        when(inventoryMapper.getBySkuCode("ABC")).thenReturn(inventory);

        Inventory result = inventoryService.getBySkuCode("ABC");

        assertNotNull(result);
        verify(inventoryMapper, times(1)).getBySkuCode("ABC");
    }

}
