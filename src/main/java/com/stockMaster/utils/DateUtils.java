package com.stockMaster.utils;

import com.stockMaster.vo.DateVo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.IsoFields;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.List;


public class DateUtils {

    // day
    public static List<DateVo> getDayRange(Integer day,LocalDate date) {
        List<DateVo> dayList = new ArrayList<>();
        LocalDate currentDate = date;
        for(int i =0;i<day;i++){
            DateVo dateVo = new DateVo(currentDate.toString(),currentDate,currentDate);
            dayList.add(dateVo);
            currentDate = currentDate.plusDays(-1);
        }
        return dayList;
    }

    // week
    public static DateVo getWeekRange(LocalDate date) {
        int weekNum = date.get(IsoFields.WEEK_OF_WEEK_BASED_YEAR);
        int year = date.getYear();
        String name = year+"-W"+weekNum;
        LocalDate start = date.with(DayOfWeek.MONDAY);
        LocalDate end = date.with(DayOfWeek.SUNDAY);
        return new DateVo(name,start, end);
    }

    // week list
    public static List<DateVo> getWeekList(int year) {
        List<DateVo> weekList = new ArrayList<>();

        LocalDate today = LocalDate.now();
        int currentYear = today.getYear();
        int currentWeekNum = today.get(IsoFields.WEEK_OF_WEEK_BASED_YEAR);

        if (currentYear == year) {
            if (today.get(IsoFields.WEEK_BASED_YEAR) != year) {
                currentWeekNum -= 1;
            }
            // 截止当前周
            for (int i = currentWeekNum; i >0; i--) {
                LocalDate monday = LocalDate.of(year, 1, 4)
                        .with(IsoFields.WEEK_OF_WEEK_BASED_YEAR, i)
                        .with(DayOfWeek.MONDAY);
                LocalDate sunday = monday.with(DayOfWeek.SUNDAY);
                String name = year + "-W" + i;
                weekList.add(new DateVo(name, monday, sunday));
            }
        } else {
            // 展示所有周
            LocalDate lastWeekDate = LocalDate.of(year, 12, 28);
            int lastWeekNumber = lastWeekDate.get(IsoFields.WEEK_OF_WEEK_BASED_YEAR);
            for (int i = lastWeekNumber; i > 0; i--) {
                LocalDate monday = LocalDate.of(year, 1, 4)
                        .with(IsoFields.WEEK_OF_WEEK_BASED_YEAR, i)
                        .with(DayOfWeek.MONDAY);
                LocalDate sunday = monday.with(DayOfWeek.SUNDAY);
                String name = year + "-W" + i;
                weekList.add(new DateVo(name, monday, sunday));
            }
        }
        return weekList;
    }


    // month
    public static DateVo getMonthRange(LocalDate date) {
        LocalDate start = date.with(TemporalAdjusters.firstDayOfMonth());
        LocalDate end = date.with(TemporalAdjusters.lastDayOfMonth());
        String name = date.format(DateTimeFormatter.ofPattern("yyyy-MM"));
        return new DateVo(name,start, end);
    }

    // monthList
    public static List<DateVo> getMonthList(int year) {
        List<DateVo> monthList = new ArrayList<>();
        LocalDate today = LocalDate.now();
        int currentYear = today.getYear();
        int maxMonth = (currentYear == year) ? today.getMonthValue() : 12;
        for (int month = maxMonth; month >0; month--) {
            LocalDate firstDay = LocalDate.of(year, month, 1);
            LocalDate lastDay = firstDay.withDayOfMonth(firstDay.lengthOfMonth());
            String name = firstDay.format(DateTimeFormatter.ofPattern("yyyy-MM"));
            monthList.add(new DateVo(name, firstDay, lastDay));
        }
        return monthList;
    }

    // year
    public static DateVo getYearRange(Integer year) {
        LocalDate date = LocalDate.of(year, 1, 1);
        LocalDate start = date.with(TemporalAdjusters.firstDayOfYear());
        LocalDate end = date.with(TemporalAdjusters.lastDayOfYear());
        String name = date.format(DateTimeFormatter.ofPattern("yyyy"));
        return new DateVo(name,start, end);
    }

}
