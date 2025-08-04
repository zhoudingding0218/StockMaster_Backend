package com.stockMaster.mapper;


import com.stockMaster.dto.DateDto;
import com.stockMaster.dto.SalesForecastQuery;
import com.stockMaster.entity.StockAlert;
import com.stockMaster.vo.OverviewVo;
import com.stockMaster.vo.TopSellingVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.math.BigDecimal;
import java.util.List;

@Mapper
public interface DataAnalyticsMapper {

    List<TopSellingVo> getTopSellingRank(DateDto dateDto);

    @Select("select count(distinct sales_order_id) from sales_order_detail where DATE(create_time)=#{date}")
    Integer getOrders(String date);

    @Select("select sum(quantity) from sales_order_detail where DATE(create_time)=#{date}")
    Integer getSales(String date);

    @Select("select sum(quantity) from sales_order_detail where DATE(create_time) between #{start} and #{end}")
    Integer getSalesRange(String start,String end);

    @Select("select sum(total_amount) from sales_order where DATE(create_time)=#{date}")
    BigDecimal getSalesAmount(String date);

    @Select("select sum(total_amount) from sales_order where DATE(create_time) between #{start} and #{end}")
    BigDecimal getSalesAmountRange(String start,String end);

    @Select("select count(distinct id) from sales_order where DATE(create_time)=#{date} and status=0")
    Integer getPendingOrders(String date);

    @Select("select count(distinct id) from sales_order where DATE(create_time)=#{date} and status=1")
    Integer getCompletedOrders(String date);

    @Select("select count(distinct id) from sales_order where DATE(create_time)=#{date} and status=2")
    Integer getCanceledOrders(String date);

    Integer getSalesForecast(SalesForecastQuery salesForecastQuery);

    @Select("select * from stock_alert")
    List<StockAlert> getStockAlert();

}
