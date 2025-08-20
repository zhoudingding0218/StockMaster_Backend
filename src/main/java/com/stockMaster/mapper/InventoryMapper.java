package com.stockMaster.mapper;

import com.github.pagehelper.Page;
import com.stockMaster.annotation.AutoFill;
import com.stockMaster.dto.InventoryQuery;
import com.stockMaster.dto.InventoryTransactionQuery;
import com.stockMaster.entity.Inventory;
import com.stockMaster.entity.InventoryTransaction;
import com.stockMaster.entity.Product;
import com.stockMaster.enumeration.OperationType;
import com.stockMaster.vo.InventoryTransactionVo;
import com.stockMaster.vo.InventoryVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface InventoryMapper {

    Page<InventoryVo> pageQuery(InventoryQuery inventoryQuery);

    void insert(Inventory inventory);

    void insertTransaction(InventoryTransaction transaction);

    @Select("select * from inventory where id=#{inventoryId}")
    Inventory getById(Long inventoryId);

    void update(Inventory inventory);

    Page<InventoryTransactionVo> transactionPageQuery(InventoryTransactionQuery inventoryTransactionQuery);

    @Select("select * from inventory")
    List<Inventory> getAllInventory();

    @Select("select * from inventory where sku_code=#{skuCode}")
    Inventory getBySkuCode(String skuCode);

    @Select("select * from inventory where product_id=#{productId}")
    Inventory getByProductId(Long productId);

    @Update("update inventory_transaction set sku_code=#{skuCode} where inventory_id=#{inventoryId}")
    void updateSkuCodeByInventoryId(Long inventoryId, String skuCode);
}
