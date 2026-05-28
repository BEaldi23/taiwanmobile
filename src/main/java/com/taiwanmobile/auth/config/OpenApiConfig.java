package com.taiwanmobile.auth.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI authApi() {
        return new OpenAPI().info(
                new Info()
                        .title("User Authentication API")
                        .description("In-memory user registration and login service")
                        .version("1.0.0")
        );
    }
}
