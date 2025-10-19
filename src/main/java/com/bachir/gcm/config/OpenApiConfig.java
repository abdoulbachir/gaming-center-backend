package com.bachir.gcm.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI api() {
        return new OpenAPI().info(
                new Info()
                        .title("Gaming Center Management API")
                        .description("Backend API for Gaming Center")
                        .version("0.1.0")
        );
    }
}
