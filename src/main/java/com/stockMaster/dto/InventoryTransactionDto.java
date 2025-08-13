package com.stockMaster.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InventoryTransactionDto implements Serializable {

    private Long salesOrderId;

    private Long inventoryId;

    private String number;

    private Integer type;

    private String color;

    private String size;

    private Integer stock;

    private String remark;

}
