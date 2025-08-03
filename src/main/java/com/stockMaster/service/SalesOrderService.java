package com.stockMaster.service;

import com.stockMaster.common.PageResult;
import com.stockMaster.dto.SalesOrderDto;
import com.stockMaster.dto.SalesOrderQuery;
import com.stockMaster.vo.SalesOrderVo;

public interface SalesOrderService {

    void save(SalesOrderDto salesOrderDto);

    PageResult getSalesOrderList(SalesOrderQuery salesOrderQuery);

    SalesOrderVo getSalesOrderInfo(Long orderId);

    void updateStatus(Integer status,Long id);
}
