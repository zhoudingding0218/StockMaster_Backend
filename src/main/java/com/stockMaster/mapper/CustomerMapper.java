package com.stockMaster.mapper;

import com.github.pagehelper.Page;
import com.stockMaster.dto.CustomerQuery;
import com.stockMaster.entity.Customer;
import com.stockMaster.entity.SalesOrder;
import com.stockMaster.vo.CustomerInfoVo;
import com.stockMaster.vo.CustomerVo;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.math.BigDecimal;
import java.util.List;

@Mapper
public interface CustomerMapper {

    void insert(Customer customer);

    Page<CustomerInfoVo> pageQuery(CustomerQuery customerQuery);

    void update(Customer customer);

    @Select("select * from customer where id=#{customerId}")
    Customer getById(Long customerId);

    @Select("select * from customer")
    List<CustomerVo> getAllCustomer();

    @Select("select count(*) from sales_order where customer_id=#{customerId}")
    Integer getOrderByCustomer(Long customerId);

    @Select("select sum(total_amount) from sales_order where customer_id=#{customerId}")
    BigDecimal getAmountByCustomer(Long customerId);

    @Select("select * from sales_order where customer_id=#{customerId}")
    List<SalesOrder> getSalesOrderList(Long customerId);

}
