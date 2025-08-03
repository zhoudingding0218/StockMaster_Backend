package com.stockMaster.service;

import com.stockMaster.common.PageResult;
import com.stockMaster.dto.CustomerQuery;
import com.stockMaster.entity.Customer;
import com.stockMaster.entity.SalesOrder;
import com.stockMaster.vo.CustomerVo;

import java.util.List;

public interface CustomerService {

    void save(Customer customer);

    PageResult getCustomerList(CustomerQuery customerQuery);

    Customer getById(Long customerId);

    void update(Customer customer);

    List<CustomerVo> getAll();

    List<SalesOrder> getAllOrderOfCustomer(Long customerId);
}
