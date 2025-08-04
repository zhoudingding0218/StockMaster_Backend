package com.stockMaster.service;

import com.stockMaster.common.PageResult;
import com.stockMaster.dto.ProductInfoQuery;
import com.stockMaster.dto.ProductQuery;
import com.stockMaster.entity.Product;

import java.util.List;
import java.util.Map;


public interface ProductService {

    PageResult getProductList(ProductQuery productQuery);

    void save(Product product);

    Product getById(Long productId);

    void update(Product product);

    void delete(Long productId);

    void updateStatus(Integer  status, Long id);

    List<Map<String,Object>> getAllTypes();

    List<Map<String,Object>> getAllSkuCode(ProductInfoQuery productInfoQuery);

    List<Map<String,Object>> getAllProductNumber(ProductInfoQuery productInfoQuery);

    List<Map<String,Object>> getAllProductColor(ProductInfoQuery productInfoQuery);

    List<Map<String,Object>> getAllProductSize(ProductInfoQuery productInfoQuery);

}
