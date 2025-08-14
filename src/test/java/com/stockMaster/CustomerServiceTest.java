package com.stockMaster;

import com.github.pagehelper.Page;
import com.stockMaster.common.PageResult;
import com.stockMaster.dto.CustomerQuery;
import com.stockMaster.entity.Customer;
import com.stockMaster.entity.SalesOrder;
import com.stockMaster.mapper.CustomerMapper;
import com.stockMaster.service.impl.CustomerServiceImpl;
import com.stockMaster.vo.CustomerInfoVo;
import com.stockMaster.vo.CustomerVo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class CustomerServiceTest {

    @InjectMocks
    private CustomerServiceImpl customerService;

    @Mock
    private CustomerMapper customerMapper;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testSave() {
        Customer customer = new Customer();
        customer.setName("Alice");
        customerService.save(customer);
        verify(customerMapper, times(1)).insert(customer);
        assertNotNull(customer.getCreateTime());
    }

    @Test
    void testGetCustomerList() {
        CustomerQuery query = new CustomerQuery();
        query.setPage(1);
        query.setPageSize(10);

        CustomerInfoVo customerVo = new CustomerInfoVo();
        customerVo.setId(1L);

        Page<CustomerInfoVo> mockPage = new Page<>();
        mockPage.add(customerVo);
        mockPage.setTotal(1);

        when(customerMapper.pageQuery(query)).thenReturn(mockPage);
        when(customerMapper.getOrderByCustomer(1L)).thenReturn(5);
        when(customerMapper.getAmountByCustomer(1L)).thenReturn(BigDecimal.valueOf(100));

        PageResult result = customerService.getCustomerList(query);

        assertEquals(1, result.getTotal());
        assertEquals(1, result.getRecords().size());
        assertEquals(BigDecimal.valueOf(100), ((CustomerInfoVo) result.getRecords().get(0)).getTotalSpend());
        assertEquals(5, ((CustomerInfoVo) result.getRecords().get(0)).getTotalOrders());
    }

    @Test
    void testGetById() {
        Customer customer = new Customer();
        customer.setId(1L);
        when(customerMapper.getById(1L)).thenReturn(customer);

        Customer result = customerService.getById(1L);

        assertEquals(1L, result.getId());
    }

    @Test
    void testUpdate() {
        Customer customer = new Customer();
        customer.setId(1L);

        customerService.update(customer);

        verify(customerMapper, times(1)).update(customer);
    }

    @Test
    void testGetAll() {
        CustomerVo vo = new CustomerVo();
        when(customerMapper.getAllCustomer()).thenReturn(Collections.singletonList(vo));

        List<CustomerVo> result = customerService.getAll();

        assertEquals(1, result.size());
    }

    @Test
    void testGetAllOrderOfCustomer() {
        SalesOrder order = new SalesOrder();
        when(customerMapper.getSalesOrderList(1L)).thenReturn(Collections.singletonList(order));

        List<SalesOrder> result = customerService.getAllOrderOfCustomer(1L);

        assertEquals(1, result.size());
    }
}
