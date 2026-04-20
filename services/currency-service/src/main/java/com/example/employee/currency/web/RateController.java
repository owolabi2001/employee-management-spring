package com.example.employee.currency.web;

import com.example.employee.currency.rate.ExchangeRateService;
import com.example.employee.currency.web.dto.RateResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/rates")
public class RateController {

    private final ExchangeRateService exchangeRateService;
    private final String providerLabel;

    public RateController(
            ExchangeRateService exchangeRateService,
            @Value("${app.currency.provider:open-er}") String providerLabel
    ) {
        this.exchangeRateService = exchangeRateService;
        this.providerLabel = providerLabel;
    }

    @GetMapping
    public RateResponse latest(
            @RequestParam String from,
            @RequestParam String to
    ) {
        return new RateResponse(
                from.toUpperCase(),
                to.toUpperCase(),
                exchangeRateService.rate(from, to),
                providerLabel
        );
    }
}
