package com.stockMaster;

import com.stockMaster.common.PageResult;
import com.stockMaster.common.R;
import com.stockMaster.controller.InventoryController;
import com.stockMaster.controller.ProductController;
import com.stockMaster.dto.InventoryQuery;
import com.stockMaster.dto.ProductInfoQuery;
import com.stockMaster.dto.ProductQuery;
import com.stockMaster.entity.Product;
import com.stockMaster.service.InventoryService;
import com.stockMaster.service.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

public class ProductControllerTest {

    @Mock
    private ProductService productService;

    @InjectMocks
    private ProductController productController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetProductList() {
        ProductQuery productQuery = new ProductQuery();
        PageResult pageInfo = new PageResult();
        when(productService.getProductList(productQuery)).thenReturn(pageInfo);
        R<PageResult> result = productController.list(productQuery);
        assertEquals(pageInfo, result.getData());
    }

    @Test
    void testSaveProduct() {
        Product product = new Product();
        R<String> result = productController.save(product);
        assertEquals("Product added successfully", result.getData());
    }

    @Test
    void testGetProductById() {
        Product product = new Product();
        product.setId(1L);
        when(productService.getById(1L)).thenReturn(product);
        R<Product> result = productController.getById(1L);
        assertEquals(product, result.getData());
    }

    @Test
    void testUpdate() {
        Product product = new Product();
        R<String> result = productController.update(product);
        assertEquals("Product updated successfully", result.getData());
    }

    @Test
    void testDelete() {
        R<String> result = productController.delete(1L);
        assertEquals("Product delete successfully", result.getData());
    }

    @Test
    void testUpdateStatus() {
        Product product = new Product();
        product.setId(1L);
        R<String> result = productController.updateStatus(0,product.getId());
        assertEquals("Product status updated successfully", result.getData());
    }

    @Test
    void testGetAllType() {
        List<Map<String,Object>> typeList = new ArrayList<>();
        when(productService.getAllTypes()).thenReturn(typeList);
        R<List<Map<String,Object>>> result = productController.getAllType();
        assertEquals(typeList, result.getData());
    }

    @Test
    void testGetAllSkuCode() {
        ProductInfoQuery productInfoQuery = new ProductInfoQuery();
        List<Map<String,Object>> skuList = new ArrayList<>();
        when(productService.getAllSkuCode(productInfoQuery)).thenReturn(skuList);
        R<List<Map<String,Object>>> result = productController.getAllSkuCode(productInfoQuery);
        assertEquals(skuList, result.getData());
    }

    @Test
    void testGetAllProductNumber() {
        ProductInfoQuery productInfoQuery = new ProductInfoQuery();
        List<Map<String,Object>> numberList = new ArrayList<>();
        when(productService.getAllProductNumber(productInfoQuery)).thenReturn(numberList);
        R<List<Map<String,Object>>> result = productController.getAllProductNumber(productInfoQuery);
        assertEquals(numberList, result.getData());
    }

    @Test
    void testGetAllProductColor() {
        ProductInfoQuery productInfoQuery = new ProductInfoQuery();
        List<Map<String,Object>> colorList = new ArrayList<>();
        when(productService.getAllProductColor(productInfoQuery)).thenReturn(colorList);
        R<List<Map<String,Object>>> result = productController.ProductColor(productInfoQuery);
        assertEquals(colorList, result.getData());
    }

    @Test
    void testGetAllProductSize() {
        ProductInfoQuery productInfoQuery = new ProductInfoQuery();
        List<Map<String,Object>> sizeList = new ArrayList<>();
        when(productService.getAllProductSize(productInfoQuery)).thenReturn(sizeList);
        R<List<Map<String,Object>>> result = productController.getAllProductSize(productInfoQuery);
        assertEquals(sizeList, result.getData());
    }
}
