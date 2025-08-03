package com.stockMaster.mapper;

import com.github.pagehelper.Page;
import com.stockMaster.dto.SalesOrderQuery;
import com.stockMaster.entity.SalesOrder;
import com.stockMaster.vo.SalesOrderVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface SalesOrderMapper {

    void insert(SalesOrder salesOrder);

    Page<SalesOrderVo> pageQuery(SalesOrderQuery salesOrderQuery);

    @Select("select * from sales_order left join customer on sales_order.customer_id = customer.id where sales_order.id = #{orderId}")
    SalesOrderVo getSalesOrderInfo(Long orderId);

    @Select("select * from sales_order where id=#{orderId}")
    SalesOrder getById(Long orderId);

    void update(SalesOrder salesOrder);
}
