package edu.cibertec.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;

@Configuration
public class SwaggerConfig {
    @Bean
    public OpenAPI appOpenAPI() {
        return new OpenAPI()
        .info(new Info()
        .title("API - Auth & User")
        .version("1.0")
        .description("API para gestión de usuarios y su seguridad")
        .contact(new Contact()
            .name("NextGen Solutions")
        )
        );
    }
}
