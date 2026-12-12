package com.bulkflow.supply.platform.u20241d920.shared.infrastructure.documentation.openapi.configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfiguration {
    @Value("${spring.application.name}") private String name;
    @Value("${documentation.application.description}") private String description;
    @Value("${documentation.application.version}") private String version;

    @Bean
    public OpenAPI platformOpenApi() {
        return new OpenAPI().info(new Info().title(name).description(description).version(version));
    }
}
