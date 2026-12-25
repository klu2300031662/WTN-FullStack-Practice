package com.wtn.studentmanagement.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI studentManagementAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Student Management REST API")
                        .version("1.0")
                        .description(
                            "WTN Student Management System API Documentation")
                        .contact(new Contact()
                                .name("Shaik Abdul Kalam Azaad")));
    }
}