package com.stockMaster.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "email")
@Data
public class EmailProperties {

    private String username;

    private String password;

    private String host;

    private int port;

    private boolean ssl;

    private String protocol;

}
