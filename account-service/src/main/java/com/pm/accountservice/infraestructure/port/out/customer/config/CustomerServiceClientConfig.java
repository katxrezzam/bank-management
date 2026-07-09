package com.pm.accountservice.infraestructure.port.out.customer.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class CustomerServiceClientConfig {

    @Bean
    public WebClient customerServiceWebClient(
            WebClient.Builder builder,
            @Value("${customer-service.base-url}" ) String baseUrl
    ) {
        return builder.baseUrl(baseUrl).build();
    }
}
