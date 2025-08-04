package com.stockMaster.vo;

import com.stockMaster.entity.Permission;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DateVo implements Serializable {

    private String name;

    private LocalDate start;

    private LocalDate end;

}
