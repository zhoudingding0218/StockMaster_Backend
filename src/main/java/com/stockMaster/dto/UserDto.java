package com.stockMaster.dto;

import com.stockMaster.entity.Product;
import lombok.Data;

import java.io.Serializable;

@Data
public class UserDto extends Product implements Serializable {

    private String username;

    private String email;

    private Long role;

}
