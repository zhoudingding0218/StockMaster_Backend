package com.stockMaster;

import com.github.pagehelper.Page;
import com.stockMaster.common.PageResult;
import com.stockMaster.dto.*;
import com.stockMaster.entity.*;
import com.stockMaster.mapper.*;
import com.stockMaster.service.impl.ProductServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

public class ProductServiceTest {

    @InjectMocks
    private ProductServiceImpl productService;

    @Mock
    private ProductMapper productMapper;

    @Mock
    private InventoryMapper inventoryMapper;

    private ProductQuery productQuery;
    private Product product;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        productQuery = new ProductQuery();
        productQuery.setPage(1);
        productQuery.setPageSize(10);

        product = new Product();
        product.setId(1L);
        product.setProductNumber("A123");
        product.setColor("Red");
        product.setSize("M");
    }

    @Test
    void testGetProductList() {
        Page<Product> page = new Page<>();
        page.add(product);
        page.setTotal(1);

        when(productMapper.pageQuery(productQuery)).thenReturn(page);

        PageResult result = productService.getProductList(productQuery);

        assertEquals(1, result.getTotal());
        assertEquals(1, result.getRecords().size());
        verify(productMapper, times(1)).pageQuery(productQuery);
    }

    @Test
    void testSave() {

        doAnswer(invocation -> {
            Product arg = invocation.getArgument(0);
            arg.setId(1L);
            return null;
        }).when(productMapper).insert(any(Product.class));

        productService.save(product);

        ArgumentCaptor<Product> productCaptor = ArgumentCaptor.forClass(Product.class);
        verify(productMapper).insert(productCaptor.capture());
        Product savedProduct = productCaptor.getValue();
        assertEquals("A123-Red-M", savedProduct.getSkuCode());
        assertEquals(0, savedProduct.getStatus());

        ArgumentCaptor<Inventory> invCaptor = ArgumentCaptor.forClass(Inventory.class);
        verify(inventoryMapper).insert(invCaptor.capture());
        Inventory savedInventory = invCaptor.getValue();
        assertEquals("A123-Red-M", savedInventory.getSkuCode());
        assertEquals(0, savedInventory.getStock());
        assertEquals(1L, savedInventory.getProductId());
    }

    @Test
    void testGetById() {
        when(productMapper.getById(1L)).thenReturn(product);

        Product result = productService.getById(1L);

        assertNotNull(result);
        assertEquals("A123", result.getProductNumber());
        verify(productMapper).getById(1L);
    }

    @Test
    void testUpdate() {
        productService.update(product);
        verify(productMapper).update(product);
    }

    @Test
    void testDelete() {
        productService.delete(1L);
        verify(productMapper).delete(1L);
    }

    @Test
    void testUpdateStatus() {
        when(productMapper.getById(1L)).thenReturn(product);

        productService.updateStatus(1, 1L);

        assertEquals(1, product.getStatus());
        verify(productMapper).update(product);
    }

    @Test
    void testGetAllTypes() {
        when(productMapper.getAllTypes()).thenReturn(Arrays.asList("Shirt", "Pants"));

        List<Map<String, Object>> result = productService.getAllTypes();

        assertEquals(2, result.size());
        assertEquals("Shirt", result.get(0).get("id"));
        assertEquals("Shirt", result.get(0).get("label"));
    }

    @Test
    void testGetAllSkuCode() {
        ProductInfoQuery query = new ProductInfoQuery();
        when(productMapper.getAllProductSku(query)).thenReturn(Arrays.asList("SKU1", "SKU2"));

        List<Map<String, Object>> result = productService.getAllSkuCode(query);

        assertEquals(3, result.size());
        assertEquals("All", result.get(0).get("id"));
        assertEquals("SKU1", result.get(1).get("id"));
    }

    @Test
    void testGetAllProductNumber() {
        ProductInfoQuery query = new ProductInfoQuery();
        when(productMapper.getAllProductNumber(query)).thenReturn(Arrays.asList("P001", "P002"));

        List<Map<String, Object>> result = productService.getAllProductNumber(query);

        assertEquals(2, result.size());
        assertEquals("P001", result.get(0).get("id"));
    }

    @Test
    void testGetAllProductColor() {
        ProductInfoQuery query = new ProductInfoQuery();
        when(productMapper.getAllProductColor(query)).thenReturn(Arrays.asList("Red", "Blue"));

        List<Map<String, Object>> result = productService.getAllProductColor(query);

        assertEquals(2, result.size());
        assertEquals("Red", result.get(0).get("id"));
    }

    @Test
    void testGetAllProductSize() {
        ProductInfoQuery query = new ProductInfoQuery();
        Product p1 = new Product();
        p1.setId(10L);
        p1.setSize("M");

        when(productMapper.getAllProductSize(query)).thenReturn(Collections.singletonList(p1));

        List<Map<String, Object>> result = productService.getAllProductSize(query);

        assertEquals(1, result.size());
        assertEquals(10L, result.get(0).get("id"));
        assertEquals("M", result.get(0).get("label"));
    }

}
