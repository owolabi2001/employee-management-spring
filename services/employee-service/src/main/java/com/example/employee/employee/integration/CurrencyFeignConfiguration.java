package com.example.employee.employee.integration;

import feign.RequestInterceptor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;

public class CurrencyFeignConfiguration {

    @Bean
    public RequestInterceptor internalApiKeyInterceptor(
            @Value("${app.currency.internal-api-key:changeme-internal}") String apiKey
    ) {
        return template -> template.header(InternalApiHeaders.INTERNAL_API_KEY, apiKey);
    }
}
