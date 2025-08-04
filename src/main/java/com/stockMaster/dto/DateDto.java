package com.stockMaster.dto;

import com.stockMaster.entity.Product;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;

@Data
public class DateDto  implements Serializable {

    private Integer type;

    private Integer year;

    private String start;

    private String end;

}
