package com.example.employee.currency.rate;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@ConditionalOnProperty(name = "app.currency.provider", havingValue = "stub", matchIfMissing = false)
public class StubCurrencyRateProvider implements CurrencyRateProvider {

    @Override
    public BigDecimal getRate(String from, String to) {
        if (from.equalsIgnoreCase(to)) {
            return BigDecimal.ONE;
        }
        return new BigDecimal("1600.00");
    }
}
