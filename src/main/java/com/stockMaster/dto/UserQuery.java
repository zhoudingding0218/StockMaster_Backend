package com.stockMaster.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class UserQuery implements Serializable {

    private int page=1;

    private int pageSize=100;

    private String username;


}
