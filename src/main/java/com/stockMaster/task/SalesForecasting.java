package com.stockMaster.task;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Date;

/**
 * scheduled task
 */
@Component
@Slf4j
public class SalesForecasting {

    static RestTemplate restTemplate = new RestTemplate();
    static final String forecastServiceUrl = "http://127.0.0.1:5000/salesForecast";

    @Scheduled(cron = "0 0 * * * ?")
    public static void triggerSalesForecast() {
        log.info("start scheduled task...");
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

