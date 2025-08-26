package com.stockMaster.controller;

import com.stockMaster.common.PageResult;
import com.stockMaster.common.R;
import com.stockMaster.dto.ProductInfoQuery;
import com.stockMaster.dto.ProductQuery;
import com.stockMaster.entity.Product;
import com.stockMaster.service.ProductService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/product")
@Slf4j
public class ProductController {

    @Autowired
    private ProductService productService;

    // get product list
    @GetMapping("/list")
    public R<PageResult> list(ProductQuery productQuery){
        PageResult list = productService.getProductList(productQuery);
        return R.success(list);
    }

    // save product
    @PostMapping()
    public R<String> save(@RequestBody Product product){
        productService.save(product);
        return R.success("Product saved successfully");
    }

    // get product information depend on productId
    @GetMapping("/{productId}")
    public R<Product> getById(@PathVariable Long productId){
        Product product = productService.getById(productId);
        return R.success(product);
    }

    // update product
    @PutMapping()
    public R<String> update(@RequestBody Product product){
        productService.update(product);
        return R.success("Product updated successfully");
    }

    // delete product
    @DeleteMapping("/{productId}")
    public R<String> delete(@PathVariable Long productId){
        productService.delete(productId);
        return R.success("Product delete successfully");
    }

    // update product status
    @PutMapping("/status/{status}")
    public R<String> updateStatus(@PathVariable Integer status,Long id){
        productService.updateStatus(status,id);
        return R.success("Product status updated successfully");
    }

    // get all type of product
    @GetMapping("/allType")
    public R<List<Map<String,Object>>> getAllType(){
        List<Map<String,Object>> typeList = productService.getAllTypes();
        return R.success(typeList);
    }

    // get all sku_code of product
    @GetMapping("/allSkuCode")
    public R<List<Map<String,Object>>> getAllSkuCode(ProductInfoQuery productInfoQuery){
        List<Map<String,Object>> skuList = productService.getAllSkuCode(productInfoQuery);
        return R.success(skuList);
    }

    // get all product number of product
    @GetMapping("/allProductNumber")
    public R<List<Map<String,Object>>> getAllProductNumber(ProductInfoQuery productInfoQuery){
        List<Map<String,Object>> numberList = productService.getAllProductNumber(productInfoQuery);
        return R.success(numberList);
    }

    // get all color of product
    @GetMapping("/allProductColor")
    public R<List<Map<String,Object>>> ProductColor(ProductInfoQuery productInfoQuery){
        List<Map<String,Object>> colorList = productService.getAllProductColor(productInfoQuery);
        return R.success(colorList);
    }

    // get all size of product
    @GetMapping("/allProductSize")
    public R<List<Map<String,Object>>> getAllProductSize(ProductInfoQuery productInfoQuery){
        log.info(productInfoQuery.toString());
        List<Map<String,Object>> sizeList = productService.getAllProductSize(productInfoQuery);
        return R.success(sizeList);
    }

}
