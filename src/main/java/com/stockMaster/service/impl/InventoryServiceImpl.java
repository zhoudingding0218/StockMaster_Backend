package com.stockMaster.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.stockMaster.common.PageResult;
import com.stockMaster.dto.InventoryQuery;
import com.stockMaster.mapper.InventoryMapper;
import com.stockMaster.service.InventoryService;
import com.stockMaster.vo.InventoryVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
}
