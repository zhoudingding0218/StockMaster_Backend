package com.stockMaster.mapper;

import com.github.pagehelper.Page;
import com.stockMaster.annotation.AutoFill;
import com.stockMaster.dto.ProductInfoQuery;
import com.stockMaster.dto.ProductQuery;
import com.stockMaster.entity.Product;
import com.stockMaster.enumeration.OperationType;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ProductMapper {

    Page<Product> pageQuery(ProductQuery productQuery);

    @AutoFill(value= OperationType.INSERT)
    void insert(Product product);

    @Select("select * from product where id=#{productId}")
    Product getById(Long productId);

    @AutoFill(value = OperationType.UPDATE)
    void update(Product product);

    @Delete("delete from product where id=#{productId}")
    void delete(Long productId);

    @Select("SELECT distinct type from product")
    List<String> getAllTypes();

    @Select("SELECT distinct sku_code from product where type=#{type}")
    List<String> getAllProductSku(ProductInfoQuery productInfoQuery);

    List<String> getAllProductNumber(ProductInfoQuery productInfoQuery);

    List<String> getAllProductColor(ProductInfoQuery productInfoQuery);

    List<Product> getAllProductSize(ProductInfoQuery productInfoQuery);

    @Select("SELECT * from product where sku_code=#{skuCode}")
    Product getBySkuCode(String skuCode);
}
