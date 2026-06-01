package com.incode.assessment.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI backendAssignmentOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Assessment API")
                        .description("Technical backend assessment service")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Antonio Casillas")));
    }
}