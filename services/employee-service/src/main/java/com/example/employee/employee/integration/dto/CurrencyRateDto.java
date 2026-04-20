package com.example.employee.employee.integration.dto;

import java.math.BigDecimal;

public record CurrencyRateDto(
        String from,
        String to,
        BigDecimal rate,
        String provider
) {
}
