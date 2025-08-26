package com.stockMaster.service.impl;

import com.stockMaster.dto.DateDto;
import com.stockMaster.dto.SalesForecastQuery;
import com.stockMaster.dto.SalesTrendQuery;
import com.stockMaster.entity.Inventory;
import com.stockMaster.mapper.ConfigurationMapper;
import com.stockMaster.mapper.DataAnalyticsMapper;
import com.stockMaster.mapper.InventoryMapper;
import com.stockMaster.service.ConfigurationService;
import com.stockMaster.service.DataAnalyticsService;
import com.stockMaster.service.EmailService;
import com.stockMaster.utils.DateUtils;
import com.stockMaster.vo.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

@Service
@Slf4j
public class DataAnalyticsServiceImpl implements DataAnalyticsService {

    @Autowired
    private DataAnalyticsMapper dataAnalyticsMapper;

    @Autowired
    private InventoryMapper inventoryMapper;

    @Autowired
    private ConfigurationService configurationService;

    @Autowired
    private EmailService emailService;

    @Override
    public List<TopSellingVo> getTopSellingRank(DateDto dateDto) {
        List<TopSellingVo> list = dataAnalyticsMapper.getTopSellingRank(dateDto);
        // set rank number
        for(int i=0;i<list.size();i++){
            TopSellingVo topSellingVo = list.get(i);
            topSellingVo.setRank(i+1);
        }
        return list;
    }

    @Override
    @Transactional
    public OverviewVo overview(String date) {
        Integer orders = dataAnalyticsMapper.getOrders(date);
        Integer sales = dataAnalyticsMapper.getSales(date);
        if(sales==null) {
            sales = 0;
        }
        Integer lowStock = getInventoryAlert().size();
        Integer pendingOrders = dataAnalyticsMapper.getPendingOrders(date);
        Integer canceledOrders = dataAnalyticsMapper.getCanceledOrders(date);
        Integer completedOrdersOrders = dataAnalyticsMapper.getCompletedOrders(date);

        // Set the time list for the horizontal axis of the sales trend
        Map<String,Object> salesTrend = new HashMap<>();
        List<String> dayList = new ArrayList<>();
        DateVo weekRange = DateUtils.getWeekRange(LocalDate.parse(date));
        LocalDate start = weekRange.getStart();
        LocalDate end = weekRange.getEnd();
        LocalDate current = start;
        while (!current.isAfter(end)) {
            dayList.add(current.toString());
            current = current.plusDays(1);
        }
        salesTrend.put("xAxis",dayList);

        // Get the corresponding sales volume based on the time on the horizontal axis
        List<Integer> salesY = new ArrayList<>();
        List<BigDecimal> salesAmount = new ArrayList<>();
        for(int i=0;i<dayList.size();i++){
            Integer s = dataAnalyticsMapper.getSales(dayList.get(i));
            BigDecimal v =dataAnalyticsMapper.getSalesAmount(dayList.get(i));
            if(s==null){
                s=0;
            }
            if(v==null){
                v=BigDecimal.ZERO;
            }
            salesY.add(s);
            salesAmount.add(v);
        }
        salesTrend.put("sales",salesY);
        salesTrend.put("salesAmount",salesAmount);

        // get the top-selling rank
        DateDto dateDto = new DateDto();
        dateDto.setStart(start.toString());
        dateDto.setEnd(end.toString());
        List<TopSellingVo> topSellingRank = getTopSellingRank(dateDto);

        OverviewVo report = new OverviewVo(orders,sales,lowStock,pendingOrders,canceledOrders,completedOrdersOrders,salesTrend,topSellingRank);
        return report;
    }

    @Override
    public SalesTrendVo getSalesTrend(SalesTrendQuery salesTrendQuery) {
        String period = salesTrendQuery.getSalesTrendPeriod();
        Integer year = salesTrendQuery.getYear();
        String metric = salesTrendQuery.getSalesTrendMetric();
        LocalDate currentDay = LocalDate.now();

        List<String> xAxis = new ArrayList<>();
        List<Object> yAxis = new ArrayList<>();
        if (period.equals("Daily")){
            List<DateVo> dayList = DateUtils.getDayRange(7,currentDay);
            for(int i=dayList.size()-1;i>=0;i--){
                DateVo dateVo = dayList.get(i);
                xAxis.add(dateVo.getName());
                if(metric.equals("Sales Volume")){
                    Integer sales = dataAnalyticsMapper.getSales(dateVo.getStart().toString());
                    if(sales==null){
                        sales=0;
                    }
                    yAxis.add(sales);
                } else {
                    BigDecimal sales = dataAnalyticsMapper.getSalesAmount(dateVo.getStart().toString());
                    if(sales==null){
                        sales=BigDecimal.ZERO;
                    }
                    yAxis.add(sales);
                }
            }
        } else if (period.equals("Weekly")) {
            List<DateVo> weekList = DateUtils.getWeekList(year);
            for(int i=weekList.size()-1;i>=0;i--){
                DateVo dateVo = weekList.get(i);
                xAxis.add(dateVo.getName());
                if(metric.equals("Sales Volume")){
                    Integer sales = dataAnalyticsMapper.getSalesRange(dateVo.getStart().toString(),dateVo.getEnd().toString());
                    if(sales==null){
                        sales=0;
                    }
                    yAxis.add(sales);
                } else {
                    BigDecimal sales = dataAnalyticsMapper.getSalesAmountRange(dateVo.getStart().toString(),dateVo.getEnd().toString());
                    if(sales==null){
                        sales=BigDecimal.ZERO;
                    }
                    yAxis.add(sales);
                }
            }
        } else if (period.equals("Monthly")) {
            List<DateVo> monthList = DateUtils.getMonthList(year);
            for(int i=monthList.size()-1;i>=0;i--){
                DateVo dateVo = monthList.get(i);
                xAxis.add(dateVo.getName());
                if(metric.equals("Sales Volume")){
                    Integer sales = dataAnalyticsMapper.getSalesRange(dateVo.getStart().toString(),dateVo.getEnd().toString());
                    if(sales==null){
                        sales=0;
                    }
                    yAxis.add(sales);
                } else {
                    BigDecimal sales = dataAnalyticsMapper.getSalesAmountRange(dateVo.getStart().toString(),dateVo.getEnd().toString());
                    if(sales==null){
                        sales=BigDecimal.ZERO;
                    }
                    yAxis.add(sales);
                }
            }
        }
        return new SalesTrendVo(metric,xAxis,yAxis);
    }

    @Override
    public SalesTrendVo getSalesForecast(SalesForecastQuery salesForecastQuery) {
        String period = salesForecastQuery.getForecastPeriod();
        List<String> dayList = new ArrayList<>();
        List<Integer> saleForecastList = new ArrayList<>();
        String currentDate = String.valueOf(LocalDate.now());
        if(period.equals("Next 7 days")){
            dayList = nextDays(7,currentDate);
            for(int i=0;i<dayList.size();i++){
                salesForecastQuery.setDate(dayList.get(i));
                Integer salesForecast = dataAnalyticsMapper.getSalesForecast(salesForecastQuery);
                if(salesForecast==null){
                    salesForecast=0;
                }
                saleForecastList.add(salesForecast);
            }
        } else {
            dayList = nextDays(30,currentDate);
            for(int i=0;i<dayList.size();i++){
                salesForecastQuery.setDate(dayList.get(i));
                Integer salesForecast = dataAnalyticsMapper.getSalesForecast(salesForecastQuery);
                if(salesForecast==null){
                    salesForecast=0;
                }
                saleForecastList.add(salesForecast);
            }
        }
        return new SalesTrendVo("Sales",dayList,saleForecastList);
    }

    @Override
    public List<InventoryAlertVo> getInventoryAlert() {
        List<InventoryAlertVo> result = new ArrayList<>();
        // get current stock
        List<Inventory> inventories = inventoryMapper.getAllInventory();
        // Calculate sales for the next 7 days
        String currentDate = String.valueOf(LocalDate.now());
        String end = String.valueOf(LocalDate.now().plusDays(7));
        for(int i=0;i<inventories.size();i++){
            Inventory inventory = inventories.get(i);
            String sku_code = inventory.getSkuCode();
            Integer predictedSales = dataAnalyticsMapper.getPredictedSales(sku_code,currentDate,end);
            if(predictedSales!=null && inventory.getStock()<predictedSales) {
                Integer gap = inventory.getStock()-predictedSales;
                InventoryAlertVo alertVo = new InventoryAlertVo(sku_code,inventory.getStock(),predictedSales,gap);
                result.add(alertVo);
            }
        }
        return result;
    }

    @Override
    public void sendInventoryAlert() {
        // get the receivers
        List<ReceiverVo> receivers = configurationService.getReceiverList();
        // get the inventory alert information
        List<InventoryAlertVo> data = getInventoryAlert();
        // create html content
        StringBuilder html = new StringBuilder();
        html.append("<p>There is an inventory alert. Please check the product stock.</p><hr>");
        html.append("<h4 style='text-align:center;'>Inventory Alert</h4>");
        html.append("<table border='1' cellpadding='5' cellspacing='0' align='center' >");
        html.append("<tr><th>Product</th><th>Current Stock</th><th>PredictedSales(7 days)</th><th>Stock Gap</th></tr>");

        for (int i=0;i<data.size();i++) {
            InventoryAlertVo row = data.get(i);
            html.append("<tr>")
                    .append("<td align='center'>").append(row.getSkuCode()).append("</td>")
                    .append("<td align='center'>").append(row.getCurrentStock()).append("</td>")
                    .append("<td align='center'>").append(row.getPredictedSales()).append("</td>")
                    .append("<td align='center'>").append(row.getGap()).append("</td>")
                    .append("</tr>");
        }
        html.append("</table>");

        // send email
        for(ReceiverVo receiver: receivers){
            emailService.sendEMail(receiver.getName(),"Inventory Alert",html.toString());
        }

    }

    public List<String> nextDays(Integer day,String date){
        List<String> dayList = new ArrayList<>();
        LocalDate currentDate = LocalDate.parse(date);
        for(int i =0;i<day;i++){
            currentDate = currentDate.plusDays(1);
            dayList.add(currentDate.toString());
        }
        return dayList;
    }

}
