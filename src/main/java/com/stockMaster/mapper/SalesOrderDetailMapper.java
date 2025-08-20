package com.stockMaster.mapper;

import com.stockMaster.entity.SalesOrderDetail;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface SalesOrderDetailMapper {

    void insert(SalesOrderDetail salesOrderDetail);

    void insertBatch(List<SalesOrderDetail> list);

    @Select("select * from sales_order_detail where sales_order_id=#{orderId}")
    List<SalesOrderDetail> detailList(Long orderId);

    @Update(" update sales_order_detail set sku_code=#{skuCode} where product_id=#{productId}")
    void updateSkuCodeByProductId(String skuCode,Long productId);

}
