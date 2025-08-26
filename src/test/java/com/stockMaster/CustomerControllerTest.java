package com.stockMaster;

import com.stockMaster.common.PageResult;
import com.stockMaster.common.R;
import com.stockMaster.controller.CustomerController;
import com.stockMaster.dto.CustomerQuery;
import com.stockMaster.entity.Customer;
import com.stockMaster.entity.SalesOrder;
import com.stockMaster.service.CustomerService;
import com.stockMaster.vo.CustomerVo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

public class CustomerControllerTest {

    @Mock
    private CustomerService customerService;

    @InjectMocks
    private CustomerController customerController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testSaveCustomer() {
        Customer customer = new Customer();
        customer.setName("Alice");
        customer.setType(0);
        R<String> result = customerController.save(customer);
        assertEquals("Customer added successfully", result.getData());
    }

    @Test
    void testGetCustomerList() {
        CustomerQuery customerQuery = new CustomerQuery();
        PageResult mockPageResult = new PageResult();
        when(customerService.getCustomerList(customerQuery)).thenReturn(mockPageResult);
        R<PageResult> result = customerController.getCustomerList(customerQuery);
        assertEquals(mockPageResult,result.getData());
    }

    @Test
    void testGetCustomerInfo() {
        Customer mockCustomer = new Customer();
        mockCustomer.setId(1L);
        when(customerService.getById(1L)).thenReturn(mockCustomer);
        R<Customer> result = customerController.getCustomerInfo(1L);
        assertEquals(mockCustomer,result.getData());
    }

    @Test
    void testUpdate() {
        Customer mockCustomer = new Customer();
        mockCustomer.setId(1L);
        R<String> result = customerController.update(mockCustomer);
        assertEquals("Customer updated successfully",result.getData());
    }

    @Test
    void testGetAllCustomer() {
        CustomerVo mockCustomer = new CustomerVo();
        mockCustomer.setName("Alice");
        List<CustomerVo> customerList = new ArrayList<>();
        customerList.add(mockCustomer);
        when(customerService.getAll()).thenReturn(customerList);
        R<List<CustomerVo>> result = customerController.getAllCustomer();
        assertEquals(customerList,result.getData());
    }

    @Test
    void testGetAllOrderOfCustomer() {
        List<SalesOrder> salesOrderList = new ArrayList<>();
        SalesOrder salesOrder = new SalesOrder();
        salesOrder.setCustomerId(1L);
        salesOrderList.add(salesOrder);
        when(customerService.getAllOrderOfCustomer(1L)).thenReturn(salesOrderList);
        R<List<SalesOrder>> result = customerController.getAllOrderOfCustomer(1L);
        assertEquals(salesOrderList,result.getData());
    }


}
