package com.stockMaster.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.stockMaster.common.PageResult;
import com.stockMaster.dto.CustomerQuery;
import com.stockMaster.entity.Customer;
import com.stockMaster.entity.SalesOrder;
import com.stockMaster.mapper.CustomerMapper;
import com.stockMaster.service.CustomerService;
import com.stockMaster.vo.CustomerInfoVo;
import com.stockMaster.vo.CustomerVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerMapper customerMapper;

    @Override
    public void save(Customer customer) {
        // set create time
        customer.setCreateTime(LocalDateTime.now());
        customerMapper.insert(customer);
    }

    @Override
    public PageResult getCustomerList(CustomerQuery customerQuery) {
        PageHelper.startPage(customerQuery.getPage(),customerQuery.getPageSize());
        Page<CustomerInfoVo> pageInfo = customerMapper.pageQuery(customerQuery);
        long total = pageInfo.getTotal();
        List<CustomerInfoVo> records = pageInfo.getResult();
        // Calculate the number and total amount of orders
        records.forEach(customer->{
            Integer totalOrders = customerMapper.getOrderByCustomer(customer.getId());
            BigDecimal totalSpend = customerMapper.getAmountByCustomer(customer.getId());
            if(totalSpend==null) {
                // if customer no order, then display 0
                customer.setTotalSpend(BigDecimal.valueOf(0));
            } else {
                customer.setTotalSpend(totalSpend);
            }
            customer.setTotalOrders(totalOrders);
        });
        return new PageResult(total,records);
    }

    @Override
    public Customer getById(Long customerId) {
        Customer customer = customerMapper.getById(customerId);
        return customer;
    }

    @Override
    public void update(Customer customer) {
        customerMapper.update(customer);
    }

    @Override
    public List<CustomerVo> getAll() {
        return customerMapper.getAllCustomer();
    }

    @Override
    public List<SalesOrder> getAllOrderOfCustomer(Long customerId) {
        return customerMapper.getSalesOrderList(customerId);
    }
}
