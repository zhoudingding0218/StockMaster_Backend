package com.stockMaster.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.stockMaster.common.BaseContext;
import com.stockMaster.common.PageResult;
import com.stockMaster.dto.InventoryQuery;
import com.stockMaster.dto.InventoryTransactionDto;
import com.stockMaster.dto.InventoryTransactionQuery;
import com.stockMaster.entity.Inventory;
import com.stockMaster.entity.InventoryTransaction;
import com.stockMaster.mapper.InventoryMapper;
import com.stockMaster.service.InventoryService;
import com.stockMaster.vo.InventoryTransactionVo;
import com.stockMaster.vo.InventoryVo;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class InventoryServiceImpl implements InventoryService {

    @Autowired
    private InventoryMapper inventoryMapper;

    @Override
    public PageResult getInventoryList(InventoryQuery inventoryQuery) {
        PageHelper.startPage(inventoryQuery.getPage(),inventoryQuery.getPageSize());
        Page<InventoryVo> pageInfo = inventoryMapper.pageQuery(inventoryQuery);
        Long total = pageInfo.getTotal();
        List<InventoryVo> records = pageInfo.getResult();
        return new PageResult(total,records);
    }

    @Override
    public Inventory getById(Long inventoryId) {
        return inventoryMapper.getById(inventoryId);
    }

    @Override
    public void saveTransaction(InventoryTransactionDto inventoryTransactionDto) {
        String sku_code = inventoryTransactionDto.getNumber()+"-"+inventoryTransactionDto.getColor()+"-"+inventoryTransactionDto.getSize();
        InventoryTransaction transaction = new InventoryTransaction();
        BeanUtils.copyProperties(inventoryTransactionDto,transaction);
        transaction.setSkuCode(sku_code);
        transaction.setCreateTime(LocalDateTime.now());
        transaction.setCreateUser(BaseContext.getCurrentId());
        inventoryMapper.insertTransaction(transaction);

        // Modify inventory after adding inventory transactions
        Inventory inventory = inventoryMapper.getById(inventoryTransactionDto.getInventoryId());
        Integer stock = inventory.getStock();
        Integer type = inventoryTransactionDto.getType();
        if (type==0 || type==1 || type==5 || type==7) {
            // Purchase Receipt + Return from Customer
            stock+=inventoryTransactionDto.getStock();
        } else if (type==2 || type == 3 || type == 4 || type==6 ) {
            // Return to Supplier + Scrap + Sales Shipment
            stock-=inventoryTransactionDto.getStock();
        }
        inventory.setStock(stock);
        inventoryMapper.update(inventory);
    }

    @Override
    public PageResult getTransactionList(InventoryTransactionQuery inventoryTransactionQuery) {
        PageHelper.startPage(inventoryTransactionQuery.getPage(),inventoryTransactionQuery.getPageSize());
        Page<InventoryTransactionVo> pageInfo = inventoryMapper.transactionPageQuery(inventoryTransactionQuery);
        Long total = pageInfo.getTotal();
        List<InventoryTransactionVo> records = pageInfo.getResult();
        return new PageResult(total,records);
    }

    @Override
    public Inventory getBySkuCode(String skuCode) {
        return inventoryMapper.getBySkuCode(skuCode);
    }
}
