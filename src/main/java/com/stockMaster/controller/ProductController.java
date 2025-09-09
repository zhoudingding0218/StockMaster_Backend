package com.stockMaster.controller;

import com.stockMaster.common.PageResult;
import com.stockMaster.common.R;
import com.stockMaster.dto.ProductInfoQuery;
import com.stockMaster.dto.ProductQuery;
import com.stockMaster.entity.Product;
import com.stockMaster.service.ProductService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/product")
@Slf4j
@Api(tags = "产品管理")
public class ProductController {

    @Autowired
    private ProductService productService;

    // get product list
    @GetMapping("/list")
    @ApiOperation("产品列表")
    public R<PageResult> list(ProductQuery productQuery){
        PageResult list = productService.getProductList(productQuery);
        return R.success(list);
    }

    // save product
    @PostMapping()
    @ApiOperation("添加产品")
    public R<String> save(@RequestBody Product product){
        productService.save(product);
        return R.success("Product saved successfully");
    }

    // get product information depend on productId
    @GetMapping("/{productId}")
    @ApiOperation("产品信息")
    public R<Product> getById(@PathVariable Long productId){
        Product product = productService.getById(productId);
        return R.success(product);
    }

    // update product
    @PutMapping()
    @ApiOperation("修改产品信息")
    public R<String> update(@RequestBody Product product){
        productService.update(product);
        return R.success("Product updated successfully");
    }

    // delete product
    @DeleteMapping("/{productId}")
    @ApiOperation("删除产品")
    public R<String> delete(@PathVariable Long productId){
        productService.delete(productId);
        return R.success("Product delete successfully");
    }

    // update product status
    @PutMapping("/status/{status}")
    @ApiOperation("修改产品状态")
    public R<String> updateStatus(@PathVariable Integer status,Long id){
        productService.updateStatus(status,id);
        return R.success("Product status updated successfully");
    }

    // get all type of product
    @GetMapping("/allType")
    @ApiOperation("所有产品类型")
    public R<List<Map<String,Object>>> getAllType(){
        List<Map<String,Object>> typeList = productService.getAllTypes();
        return R.success(typeList);
    }

    // get all sku_code of product
    @GetMapping("/allSkuCode")
    @ApiOperation("所有产品编码")
    public R<List<Map<String,Object>>> getAllSkuCode(ProductInfoQuery productInfoQuery){
        List<Map<String,Object>> skuList = productService.getAllSkuCode(productInfoQuery);
        return R.success(skuList);
    }

    // get all product number of product
    @GetMapping("/allProductNumber")
    @ApiOperation("所有产品编号")
    public R<List<Map<String,Object>>> getAllProductNumber(ProductInfoQuery productInfoQuery){
        List<Map<String,Object>> numberList = productService.getAllProductNumber(productInfoQuery);
        return R.success(numberList);
    }

    // get all color of product
    @GetMapping("/allProductColor")
    @ApiOperation("所有产品颜色")
    public R<List<Map<String,Object>>> ProductColor(ProductInfoQuery productInfoQuery){
        List<Map<String,Object>> colorList = productService.getAllProductColor(productInfoQuery);
        return R.success(colorList);
    }

    // get all size of product
    @GetMapping("/allProductSize")
    @ApiOperation("所有产品尺寸")
    public R<List<Map<String,Object>>> getAllProductSize(ProductInfoQuery productInfoQuery){
        List<Map<String,Object>> sizeList = productService.getAllProductSize(productInfoQuery);
        return R.success(sizeList);
    }

}
