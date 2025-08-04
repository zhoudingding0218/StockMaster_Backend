package com.stockMaster.vo;

import com.stockMaster.entity.SalesOrder;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SalesTrendVo implements Serializable {

    private String title;

    private List xAxis;

    private List yAxis;

}
