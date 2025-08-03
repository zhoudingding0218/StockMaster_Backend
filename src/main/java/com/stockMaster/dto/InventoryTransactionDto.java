package com.stockMaster.dto;

import lombok.Data;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

@Data
public class InventoryTransactionDto implements Serializable {

    private Long customerId;

    private List<Map<String, Object>> productList;

}
