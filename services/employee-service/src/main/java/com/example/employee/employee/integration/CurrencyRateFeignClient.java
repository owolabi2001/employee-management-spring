package com.example.employee.employee.integration;

import com.example.employee.employee.integration.dto.CurrencyRateDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(
        name = "currency-service",
        path = "/api/v1/rates",
        contextId = "currencyRateFeignClient",
        configuration = CurrencyFeignConfiguration.class
)
public interface CurrencyRateFeignClient {

    @GetMapping
    CurrencyRateDto getRate(@RequestParam("from") String from, @RequestParam("to") String to);
}
