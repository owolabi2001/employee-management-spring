package com.example.employee.currency.rate;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class ExchangeRateService {

    private final CurrencyRateProvider provider;

    public ExchangeRateService(CurrencyRateProvider provider) {
        this.provider = provider;
    }

    public BigDecimal rate(String from, String to) {
        return provider.getRate(from, to).setScale(8, RoundingMode.HALF_UP);
    }
}
