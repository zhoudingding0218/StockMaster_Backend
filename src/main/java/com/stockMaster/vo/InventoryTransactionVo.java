package com.stockMaster.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InventoryTransactionVo implements Serializable {

    private Long id;

    private LocalDateTime createTime;

    private Integer type;

    private Integer stock;

    private String remark;

    private String username;

}
