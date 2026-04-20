package com.example.employee.employee.salary;

import com.example.employee.employee.integration.CurrencyRateFeignClient;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class SalaryNgnProjectionService {

    private static final String NGN = "NGN";

    private final CurrencyRateFeignClient currencyRateFeignClient;

    public SalaryNgnProjectionService(CurrencyRateFeignClient currencyRateFeignClient) {
        this.currencyRateFeignClient = currencyRateFeignClient;
    }

    public BigDecimal salaryInNgn(BigDecimal amount, String salaryCurrency) {
        if (amount == null) {
            return null;
        }
        if (NGN.equalsIgnoreCase(salaryCurrency)) {
            return amount.setScale(2, RoundingMode.HALF_UP);
        }
        var rate = currencyRateFeignClient.getRate(salaryCurrency.toUpperCase(), NGN);
        return amount.multiply(rate.rate()).setScale(2, RoundingMode.HALF_UP);
    }
}
