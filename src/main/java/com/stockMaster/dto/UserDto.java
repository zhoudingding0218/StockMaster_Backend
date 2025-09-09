package com.stockMaster.dto;

import com.stockMaster.entity.Product;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class UserDto implements Serializable {

    private String username;

    private String email;

    private Long role;

    private LocalDateTime updateTime;

    private Long updateUser;

    private String password;

}
