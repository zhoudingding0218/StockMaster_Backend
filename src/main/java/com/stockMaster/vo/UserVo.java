package com.stockMaster.vo;

import com.stockMaster.entity.Permission;
import com.stockMaster.entity.Product;
import com.stockMaster.entity.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserVo implements Serializable {

    private Long id;

    private String username;

    private String email;

    private String role;

    private List<Permission> permission;

}
