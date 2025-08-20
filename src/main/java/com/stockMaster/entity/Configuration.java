package com.stockMaster.entity;

import lombok.Data;

import java.io.Serializable;

@Data
public class Configuration implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private String type;

    private String name;

    private Integer relateId;

}
