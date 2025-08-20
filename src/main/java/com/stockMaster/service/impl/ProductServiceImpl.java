package com.stockMaster.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.Page;
import com.stockMaster.common.PageResult;
import com.stockMaster.dto.ProductInfoQuery;
import com.stockMaster.dto.ProductQuery;
import com.stockMaster.entity.Inventory;
import com.stockMaster.entity.InventoryTransaction;
import com.stockMaster.entity.Product;
import com.stockMaster.mapper.InventoryMapper;
import com.stockMaster.mapper.ProductMapper;
import com.stockMaster.mapper.SalesOrderDetailMapper;
import com.stockMaster.service.ProductService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@Slf4j
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductMapper productMapper;

    @Autowired
    private InventoryMapper inventoryMapper;

    @Autowired
    private SalesOrderDetailMapper salesOrderDetailMapper;

    @Override
    public PageResult getProductList(ProductQuery productQuery) {
        PageHelper.startPage(productQuery.getPage(),productQuery.getPageSize());
        Page<Product> pageInfo = productMapper.pageQuery(productQuery);
        Long total = pageInfo.getTotal();
        List<Product> records = pageInfo.getResult();
        return new PageResult(total,records);
    }

    @Override
    public void save(Product product) {
        String productNumber = product.getProductNumber();
        String productColor = product.getColor();
        String productSize = product.getSize();
        // set status unpublish
        product.setStatus(0);
        // sku_code like A9238-yellow-S
        String sku_code = productNumber+"-"+productColor+"-"+productSize;
        product.setSkuCode(sku_code);
        productMapper.insert(product);
        // insert into inventory
        Inventory inventory = new Inventory();
        inventory.setProductId(product.getId());
        inventory.setSkuCode(sku_code);
        inventory.setStock(0);
        inventoryMapper.insert(inventory);
    }

    @Override
    public Product getById(Long productId) {
        Product product = productMapper.getById(productId);
        return product;
    }

    @Override
    public void update(Product product) {
        // update sku_code
        String productNumber = product.getProductNumber();
        String productColor = product.getColor();
        String productSize = product.getSize();
        // sku_code like A9238-yellow-S
        String sku_code = productNumber+"-"+productColor+"-"+productSize;
        product.setSkuCode(sku_code);
        productMapper.update(product);

        // update the sku_code in Inventory
        Long productId = product.getId();
        Inventory inventory = inventoryMapper.getByProductId(productId);
        inventory.setSkuCode(sku_code);
        inventoryMapper.update(inventory);

        // update the sku_code in InventoryTransaction
        Long inventoryId = inventory.getId();
        inventoryMapper.updateSkuCodeByInventoryId(inventoryId,sku_code);

        // update the sku_code in SalesOrderDetail
        salesOrderDetailMapper.updateSkuCodeByProductId(sku_code,productId);
    }

    @Override
    public void delete(Long productId) {
        productMapper.delete(productId);
    }

    @Override
    public void updateStatus(Integer status, Long id) {
        Product product = productMapper.getById(id);
        product.setStatus(status);
        productMapper.update(product);
    }

    @Override
    public List<Map<String,Object>> getAllTypes() {
        List<String> typeList = productMapper.getAllTypes();
        List<Map<String,Object>> result = new ArrayList<>();
        typeList.forEach(type->{
            Map<String,Object> map = new HashMap<>();
            map.put("id",type);
            map.put("label",type);
            result.add(map);
        });
        return result;
    }

    @Override
    public List<Map<String, Object>> getAllSkuCode(ProductInfoQuery productInfoQuery) {
        List<String> skuList = productMapper.getAllProductSku(productInfoQuery);
        List<Map<String,Object>> result = new ArrayList<>();
        Map<String,Object> all = new HashMap<>();
        all.put("id","All");
        all.put("label","All");
        result.add(all);
        skuList.forEach(sku->{
            Map<String,Object> map = new HashMap<>();
            map.put("id",sku);
            map.put("label",sku);
            result.add(map);
        });
        return result;
    }

    @Override
    public List<Map<String, Object>> getAllProductNumber(ProductInfoQuery productInfoQuery) {
        List<String> numberList = productMapper.getAllProductNumber(productInfoQuery);
        List<Map<String,Object>> result = new ArrayList<>();
        numberList.forEach(type->{
            Map<String,Object> map = new HashMap<>();
            map.put("id",type);
            map.put("label",type);
            result.add(map);
        });
        return result;
    }

    @Override
    public List<Map<String, Object>> getAllProductColor(ProductInfoQuery productInfoQuery) {
        List<String> colorList = productMapper.getAllProductColor(productInfoQuery);
        List<Map<String,Object>> result = new ArrayList<>();
        colorList.forEach(type->{
            Map<String,Object> map = new HashMap<>();
            map.put("id",type);
            map.put("label",type);
            result.add(map);
        });
        return result;
    }

    @Override
    public List<Map<String, Object>> getAllProductSize(ProductInfoQuery productInfoQuery) {
        List<Product> sizeList = productMapper.getAllProductSize(productInfoQuery);
        List<Map<String,Object>> result = new ArrayList<>();
        sizeList.forEach(product->{
            Map<String,Object> map = new HashMap<>();
            map.put("id",product.getId());
            map.put("label",product.getSize());
            result.add(map);
        });
        return result;
    }

}
