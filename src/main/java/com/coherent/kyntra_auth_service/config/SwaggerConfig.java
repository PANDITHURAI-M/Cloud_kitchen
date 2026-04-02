package com.coherent.kyntra_auth_service.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    private static final String KYNTRA_CLOUD_KITCHEN = "Kyntra  Authentication service";

    @Bean
    public OpenAPI customOpenAPI() {

        License mitLicense = new License().name("Apache 2.0").url("http://springdoc.org");
        Info info = new Info().title("Kyntra Auth service").version("1.0")
                .description("Kyntra  Backend Service End Points")
                .termsOfService("http://swagger.io/terms/")
                .license(mitLicense);
        return new OpenAPI().info(info)
                .addSecurityItem(new SecurityRequirement()
                        .addList(KYNTRA_CLOUD_KITCHEN))
                .components(new Components().addSecuritySchemes(KYNTRA_CLOUD_KITCHEN, new SecurityScheme()
                        .name(KYNTRA_CLOUD_KITCHEN)
                        .type(SecurityScheme.Type.HTTP)
                        .scheme("Bearer").bearerFormat("JWT")));
    }
}
