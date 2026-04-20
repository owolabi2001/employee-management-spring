package com.example.employee.currency.rate;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.math.BigDecimal;
import java.util.Map;

/**
 * Free tier HTTP API (no key). See <a href="https://www.exchangerate-api.com/docs/free">documentation</a>.
 * Implements {@link CurrencyRateProvider} so you can swap providers without touching callers.
 */
@Component
@ConditionalOnProperty(name = "app.currency.provider", havingValue = "open-er", matchIfMissing = true)
public class OpenErCurrencyRateProvider implements CurrencyRateProvider {

    private final RestClient restClient;

    public OpenErCurrencyRateProvider(
            @Value("${app.currency.open-er.base-url:https://open.er-api.com/v6/latest}") String baseUrl
    ) {
        this.restClient = RestClient.builder().baseUrl(baseUrl).build();
    }

    @Override
    public BigDecimal getRate(String from, String to) {
        if (from.equalsIgnoreCase(to)) {
            return BigDecimal.ONE;
        }
        String base = from.toUpperCase();
        OpenErResponse response = restClient.get()
                .uri("/{base}", base)
                .retrieve()
                .body(OpenErResponse.class);
        if (response == null || response.rates() == null) {
            throw new IllegalStateException("Unexpected exchange rate response");
        }
        BigDecimal rate = response.rates().get(to.toUpperCase());
        if (rate == null) {
            throw new IllegalArgumentException("Unknown currency pair: " + from + " -> " + to);
        }
        return rate;
    }

    public record OpenErResponse(String base_code, Map<String, BigDecimal> rates) {
    }
}
