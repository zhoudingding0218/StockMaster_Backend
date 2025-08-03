package com.stockMaster.mapper;

import com.github.pagehelper.Page;
import com.stockMaster.annotation.AutoFill;
import com.stockMaster.dto.InventoryQuery;
import com.stockMaster.entity.Inventory;
import com.stockMaster.entity.Product;
import com.stockMaster.enumeration.OperationType;
import com.stockMaster.vo.InventoryVo;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface InventoryMapper {

    Page<InventoryVo> pageQuery(InventoryQuery inventoryQuery);

    void insert(Inventory inventory);
}
