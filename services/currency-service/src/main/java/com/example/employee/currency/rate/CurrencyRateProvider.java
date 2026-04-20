package com.example.employee.currency.rate;

import java.math.BigDecimal;

public interface CurrencyRateProvider {

    /**
     * @param from ISO 4217 (e.g. USD)
     * @param to   ISO 4217 (e.g. NGN)
     * @return units of {@code to} per one unit of {@code from}
     */
    BigDecimal getRate(String from, String to);
}
