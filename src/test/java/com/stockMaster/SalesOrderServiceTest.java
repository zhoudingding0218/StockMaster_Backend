package com.stockMaster;

import com.github.pagehelper.Page;
import com.stockMaster.common.PageResult;
import com.stockMaster.dto.*;
import com.stockMaster.entity.*;
import com.stockMaster.mapper.*;
import com.stockMaster.service.InventoryService;
import com.stockMaster.service.impl.SalesOrderServiceImpl;
import com.stockMaster.vo.ProductVo;
import com.stockMaster.vo.SalesOrderVo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class SalesOrderServiceTest {

    @InjectMocks
    private SalesOrderServiceImpl salesOrderService;

    @Mock
    private ProductMapper productMapper;
    @Mock
    private SalesOrderMapper salesOrderMapper;
    @Mock
    private SalesOrderDetailMapper salesOrderDetailMapper;
    @Mock
    private InventoryMapper inventoryMapper;
    @Mock
    private InventoryService inventoryService;


    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testSave() {

        SalesOrderDto dto = new SalesOrderDto();
        dto.setCustomerId(999L);
        List<Map<String,Object>> productList = new ArrayList<>();
        Map product = new HashMap();
        product.put("number","P001");
        product.put("color","Red");
        product.put("size","M");
        product.put("num",2);
        productList.add(product);
        dto.setProductList(productList);

        Product pro = new Product();
        pro.setSkuCode("P001-Red-M");
        pro.setPrice(BigDecimal.valueOf(10));


        SalesOrderDetail detail = new SalesOrderDetail();
        detail.setProductId(100L);
        detail.setQuantity(2);

        when(salesOrderDetailMapper.detailList(anyLong())).thenReturn(Arrays.asList(detail));
        when(productMapper.getBySkuCode("P001-Red-M")).thenReturn(pro);
        when(inventoryMapper.getBySkuCode("P001-Red-M")).thenReturn(new Inventory());

        doAnswer(invocation -> {
            SalesOrder so = invocation.getArgument(0);
            so.setId(500L);
            return null;
        }).when(salesOrderMapper).insert(any(SalesOrder.class));

        salesOrderService.save(dto);

        verify(productMapper, times(1)).getBySkuCode("P001-Red-M");
        verify(salesOrderMapper, times(1)).insert(any(SalesOrder.class));
        verify(inventoryMapper, times(1)).getBySkuCode("P001-Red-M");
        verify(inventoryService, times(1)).saveTransaction(any(InventoryTransactionDto.class));
        verify(salesOrderDetailMapper, times(1)).insertBatch(anyList());

    }

    @Test
    void testGetSalesOrderList() {
        SalesOrderQuery query = new SalesOrderQuery();
        query.setPage(1);
        query.setPageSize(10);

        Page<SalesOrderVo> mockPage = new Page<>();
        mockPage.add(new SalesOrderVo());
        mockPage.setTotal(1L);

        when(salesOrderMapper.pageQuery(query)).thenReturn(mockPage);

        PageResult result = salesOrderService.getSalesOrderList(query);

        assertEquals(1L, result.getTotal());
        assertEquals(1, result.getRecords().size());
        verify(salesOrderMapper, times(1)).pageQuery(query);
    }

    @Test
    void testGetSalesOrderInfo() {
        Long orderId = 1L;
        SalesOrderVo vo = new SalesOrderVo();
        when(salesOrderMapper.getSalesOrderInfo(orderId)).thenReturn(vo);

        SalesOrderDetail detail = new SalesOrderDetail();
        detail.setProductId(100L);
        detail.setQuantity(2);

        when(salesOrderDetailMapper.detailList(orderId)).thenReturn(Arrays.asList(detail));

        Product product = new Product();
        product.setPrice(BigDecimal.valueOf(50));
        when(productMapper.getById(100L)).thenReturn(product);

        SalesOrderVo result = salesOrderService.getSalesOrderInfo(orderId);
        ProductVo productVo = (ProductVo) result.getProductList().get(0);

        assertEquals(1, result.getProductList().size());
        assertEquals(BigDecimal.valueOf(100), productVo.getTotalAmount());
    }

    @Test
    void testUpdateStatus() {
        SalesOrder order = new SalesOrder();
        order.setId(1L);
        order.setStatus(0);
        when(salesOrderMapper.getById(1L)).thenReturn(order);

        salesOrderService.updateStatus(2, 1L);

        assertEquals(2, order.getStatus());
        verify(salesOrderMapper).update(order);
    }

}
