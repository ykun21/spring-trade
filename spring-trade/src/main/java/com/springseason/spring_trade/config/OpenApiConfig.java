// config/OpenApiConfig.java
package com.springseason.spring_trade.config;

import io.swagger.v3.oas.models.*;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.*;
import org.springframework.context.annotation.*;

@Configuration
class OpenApiConfig {
  @Bean
  OpenAPI tradeApi() {
    String scheme = "bearerAuth";
    return new OpenAPI()
        .info(
            new Info()
                .title("Spring Trade API")
                .version("v1")
                .description("A Kite Connect–modeled trading backend, built to learn Spring Boot."))
        .addSecurityItem(new SecurityRequirement().addList(scheme))
        .components(
            new Components()
                .addSecuritySchemes(
                    scheme,
                    new SecurityScheme()
                        .type(SecurityScheme.Type.HTTP)
                        .scheme("bearer")
                        .bearerFormat("JWT")));
  }
}
