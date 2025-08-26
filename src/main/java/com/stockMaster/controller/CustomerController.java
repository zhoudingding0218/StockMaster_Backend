package com.stockMaster.controller;

import com.stockMaster.common.PageResult;
import com.stockMaster.common.R;
import com.stockMaster.dto.CustomerQuery;
import com.stockMaster.entity.Customer;
import com.stockMaster.entity.SalesOrder;
import com.stockMaster.service.CustomerService;
import com.stockMaster.vo.CustomerVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
@Slf4j
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    // save customer
    @PostMapping()
    public R<String> save(@RequestBody Customer customer){
        customerService.save(customer);
        return R.success("Customer added successfully");
    }

    // get customer list
    @GetMapping("/list")
    public R<PageResult> getCustomerList(CustomerQuery customerQuery){
        PageResult pageInfo = customerService.getCustomerList(customerQuery);
        return R.success(pageInfo);
    }

    // get customer information depend on customerId
    @GetMapping("/{customerId}")
    public R<Customer> getCustomerInfo(@PathVariable Long customerId){
        Customer customer = customerService.getById(customerId);
        return R.success(customer);
    }

    // update customer information
    @PutMapping()
    public R<String> update(@RequestBody Customer customer){
        customerService.update(customer);
        return R.success("Customer updated successfully");
    }

    // get All customer name
    @GetMapping("/all")
    public R<List<CustomerVo>> getAllCustomer(){
        List<CustomerVo> customerList = customerService.getAll();
        return R.success(customerList);
    }

    // get the order list of customer
    @GetMapping("/order/{customerId}")
    public R<List<SalesOrder>> getAllOrderOfCustomer(@PathVariable Long customerId){
        List<SalesOrder> salesOrderList = customerService.getAllOrderOfCustomer(customerId);
        return R.success(salesOrderList);
    }

}
