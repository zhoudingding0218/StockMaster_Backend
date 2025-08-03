package com.stockMaster.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class Product implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private String productNumber;

    private String name;

    private String type;

    private String color;

    private String size;

    private String image;

    private String skuCode;

    private Integer status;

    private BigDecimal price;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    private Long createUser;

    private Long updateUser;

}
