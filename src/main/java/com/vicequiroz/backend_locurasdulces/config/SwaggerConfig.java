package com.vicequiroz.backend_locurasdulces.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API - Locuras Dulces 🍬")
                        .version("1.0.0")
                        .description("Documentación interactiva de la API del proyecto Locuras Dulces")
                        .contact(new Contact()
                                .name("Paula Rojas y Vicente Quiroz")
                                .url("https://github.com/Paula-rojaso/Locuras_Dulces")));
    }
}
