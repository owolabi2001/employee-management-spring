package com.example.employee.currency.config;

import com.example.employee.currency.security.InternalApiKeyFilter;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    private static final String INTERNAL_API_KEY = "internal-api-key";

    @Bean
    public OpenAPI currencyOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Currency service")
                        .description("FX rates. In **Authorize**, choose **internal-api-key** and enter the same value as header `X-Internal-Api-Key` (`INTERNAL_API_KEY`, default `changeme-internal`).")
                        .version("v1"))
                .addSecurityItem(new SecurityRequirement().addList(INTERNAL_API_KEY))
                .components(new Components().addSecuritySchemes(INTERNAL_API_KEY,
                        new SecurityScheme()
                                .name(InternalApiKeyFilter.HEADER)
                                .type(SecurityScheme.Type.APIKEY)
                                .in(SecurityScheme.In.HEADER)));
    }
}
