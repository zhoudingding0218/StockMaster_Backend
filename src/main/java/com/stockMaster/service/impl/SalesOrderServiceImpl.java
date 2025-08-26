package com.stockMaster.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.stockMaster.common.BaseContext;
import com.stockMaster.common.PageResult;
import com.stockMaster.dto.InventoryTransactionDto;
import com.stockMaster.dto.SalesOrderDto;
import com.stockMaster.dto.SalesOrderQuery;
import com.stockMaster.entity.Product;
import com.stockMaster.entity.SalesOrder;
import com.stockMaster.entity.SalesOrderDetail;
import com.stockMaster.mapper.InventoryMapper;
import com.stockMaster.mapper.ProductMapper;
import com.stockMaster.mapper.SalesOrderDetailMapper;
import com.stockMaster.mapper.SalesOrderMapper;
import com.stockMaster.service.InventoryService;
import com.stockMaster.service.SalesOrderService;
import com.stockMaster.vo.ProductVo;
import com.stockMaster.vo.SalesOrderVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

@Service
@Slf4j
public class SalesOrderServiceImpl implements SalesOrderService {

    @Autowired
    private ProductMapper productMapper;

    @Autowired
    private SalesOrderMapper salesOrderMapper;

    @Autowired
    private SalesOrderDetailMapper salesOrderDetailMapper;

    @Autowired
    private InventoryMapper inventoryMapper;

    @Autowired
    private InventoryService inventoryService;

    @Transactional
    @Override
    public void save(SalesOrderDto salesOrderDto) {
        Long customerId = salesOrderDto.getCustomerId();
        Integer quantity = 0;
        BigDecimal totalAmount = BigDecimal.ZERO;
        List<SalesOrderDetail> productList = new ArrayList<>();
        // set product information and add to the list
        for(int i=0; i<salesOrderDto.getProductList().size();i++) {
            Map<String, Object> item = salesOrderDto.getProductList().get(i);
            String sku_code = item.get("number") + "-" + item.get("color") + "-" + item.get("size");
            Integer num = (Integer) item.get("num");
            quantity += num;

            Product product = productMapper.getBySkuCode(sku_code);
            SalesOrderDetail detail = new SalesOrderDetail();
            BeanUtils.copyProperties(product,detail);
            detail.setQuantity(num);
            detail.setProductId(product.getId());
            detail.setId(null);
            detail.setProductType(product.getType());
            detail.setCreateTime(LocalDateTime.now());

            BigDecimal amount = product.getPrice().multiply(BigDecimal.valueOf(num));
            totalAmount = totalAmount.add(amount);

            productList.add(detail);
        }
        // create sales order object
        SalesOrder salesOrder = new SalesOrder();
        salesOrder.setCustomerId(customerId);
        salesOrder.setStatus(0);
        salesOrder.setQuantity(quantity);
        salesOrder.setTotalAmount(totalAmount);
        salesOrder.setCreateTime(LocalDateTime.now());
        salesOrder.setCreateUser(BaseContext.getCurrentId());
        salesOrderMapper.insert(salesOrder);
        productList.forEach(item->{
            // set saleOrderId for salesOrder detail
            item.setSalesOrderId(salesOrder.getId());
            List<String> sku_code = Arrays.asList(item.getSkuCode().split("-"));
            // reduce the stock of each product
            InventoryTransactionDto inventoryDecrease = InventoryTransactionDto.builder()
                    .salesOrderId(salesOrder.getId())
                    .inventoryId(inventoryMapper.getBySkuCode(item.getSkuCode()).getId())
                    .number(sku_code.get(0))
                    .color(sku_code.get(1))
                    .size(sku_code.get(2))
                    .stock(item.getQuantity())
                    .type(4)
                    .build();
            inventoryService.saveTransaction(inventoryDecrease);
        });
        salesOrderDetailMapper.insertBatch(productList);

    }

    @Override
    public PageResult getSalesOrderList(SalesOrderQuery salesOrderQuery) {
        log.info(salesOrderQuery.toString());
        PageHelper.startPage(salesOrderQuery.getPage(),salesOrderQuery.getPageSize());
        Page<SalesOrderVo> pageInfo = salesOrderMapper.pageQuery(salesOrderQuery);
        Long total = pageInfo.getTotal();
        List<SalesOrderVo> records = pageInfo.getResult();
        return new PageResult(total,records);
    }

    @Override
    public SalesOrderVo getSalesOrderInfo(Long orderId) {
        SalesOrderVo salesOrderVo = salesOrderMapper.getSalesOrderInfo(orderId);
        List<SalesOrderDetail> details = salesOrderDetailMapper.detailList(orderId);
        List<ProductVo> productList = new ArrayList<>();
        for(int i=0;i<details.size();i++){
            SalesOrderDetail salesOrderDetail = details.get(i);
            Long productId = salesOrderDetail.getProductId();
            Product product = productMapper.getById(productId);

            ProductVo productVo = new ProductVo();
            BeanUtils.copyProperties(product,productVo);
            Integer num = salesOrderDetail.getQuantity();
            productVo.setNum(num);

            BigDecimal amount = product.getPrice().multiply(BigDecimal.valueOf(num));
            productVo.setTotalAmount(amount);

            productList.add(productVo);
        }
        salesOrderVo.setProductList(productList);
        return salesOrderVo;
    }

    @Override
    public void updateStatus(Integer status, Long id) {
        SalesOrder salesOrder = salesOrderMapper.getById(id);
        salesOrder.setStatus(status);
        // if status is cancel, the stock need to update
        if(status==2){
            List<SalesOrderDetail> salesOrderDetails = salesOrderDetailMapper.detailList(id);
            salesOrderDetails.forEach(item->{
                List<String> sku_code = Arrays.asList(item.getSkuCode().split("-"));
                // increase
                InventoryTransactionDto inventoryIncrease = InventoryTransactionDto.builder()
                        .salesOrderId(item.getSalesOrderId())
                        .inventoryId(inventoryMapper.getBySkuCode(item.getSkuCode()).getId())
                        .number(sku_code.get(0))
                        .color(sku_code.get(1))
                        .size(sku_code.get(2))
                        .stock(item.getQuantity())
                        .type(7)
                        .build();
                inventoryService.saveTransaction(inventoryIncrease);
            });
        }
        salesOrderMapper.update(salesOrder);
    }
}
