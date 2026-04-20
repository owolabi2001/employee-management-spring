package com.example.employee.currency.web;

import com.example.employee.currency.rate.ExchangeRateService;
import com.example.employee.currency.web.dto.RateResponse;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/rates")
@Validated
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
            @RequestParam
            @NotBlank(message = "from is required")
            @Pattern(regexp = "^[A-Za-z]{3}$", message = "from must be a 3-letter ISO 4217 currency code")
            String from,
            @RequestParam
            @NotBlank(message = "to is required")
            @Pattern(regexp = "^[A-Za-z]{3}$", message = "to must be a 3-letter ISO 4217 currency code")
            String to
    ) {
        return new RateResponse(
                from.toUpperCase(),
                to.toUpperCase(),
                exchangeRateService.rate(from, to),
                providerLabel
        );
    }
}
