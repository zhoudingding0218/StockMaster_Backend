package com.stockMaster.task;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Date;

/**
 * 自定义定时任务类
 */
@Component
@Slf4j
public class SalesForecasting {

    RestTemplate restTemplate = new RestTemplate();
    final String forecastServiceUrl = "localhost:8080";

    @Scheduled(cron = "0 0 0 * * ?")
    public void triggerSalesForecast() {
        try {
            ResponseEntity<String> response = restTemplate.getForEntity(forecastServiceUrl, String.class);
            if (response.getStatusCode() == HttpStatus.OK) {
                log.info("Sales forecasting triggered successfully.");
            } else {
                log.warn("Sales forecasting triggered but returned unexpected status: " + response.getStatusCode());
            }
        } catch (Exception e) {
            log.error("Error triggering sales forecasting service", e);
        }
    }
}

