package com.stockMaster.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InventoryVo implements Serializable {

    private Long id;

    private String productNumber;

    private String name;

    private String color;

    private String size;

    private String image;

    private Integer stock;

}
