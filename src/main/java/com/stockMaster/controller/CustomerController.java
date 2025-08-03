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

    @PostMapping()
    public R<String> save(@RequestBody Customer customer){
        customerService.save(customer);
        return R.success("客户添加成功");
    }

    @GetMapping("/list")
    public R<PageResult> getCustomerList(CustomerQuery customerQuery){
        PageResult pageInfo = customerService.getCustomerList(customerQuery);
        return R.success(pageInfo);
    }

    @GetMapping("/{customerId}")
    public R<Customer> getCustomerInfo(@PathVariable Long customerId){
        Customer customer = customerService.getById(customerId);
        return R.success(customer);
    }

    @PutMapping()
    public R<String> update(@RequestBody Customer customer){
        customerService.update(customer);
        return R.success("客户信息修改成功");
    }

    @GetMapping("/all")
    public R<List<CustomerVo>> getAllCustomer(){
        List<CustomerVo> customerList = customerService.getAll();
        return R.success(customerList);
    }

    @GetMapping("/order/{customerId}")
    public R<List<SalesOrder>> getAllOrderOfCustomer(@PathVariable Long customerId){
        List<SalesOrder> salesOrderList = customerService.getAllOrderOfCustomer(customerId);
        return R.success(salesOrderList);
    }

}
