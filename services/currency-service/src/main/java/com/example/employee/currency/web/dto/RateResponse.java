package com.example.employee.currency.web.dto;

import java.math.BigDecimal;

public record RateResponse(
        String from,
        String to,
        BigDecimal rate,
        String provider
) {
}
