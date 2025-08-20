package com.stockMaster.vo;

import com.stockMaster.entity.Configuration;
import com.stockMaster.entity.Customer;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReceiverVo extends Configuration implements Serializable {

    private String username;

}
