package com.stockMaster.entity;

import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class Customer implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private String name;

    private Integer type;

    private String description;

    private String address;

    private String postCode;

    private String email;

    private String phoneNumber;

    private LocalDateTime createTime;

}
