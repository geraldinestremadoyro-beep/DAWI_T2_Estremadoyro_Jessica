package com.cibertec.dawit2.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

//Documentacion de los servicios REST -> http://localhost:8080/swagger-ui.html
//Los datos coinciden con el contrato OpenAPI entregado (docs/contrato-swagger.yaml)
@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI apiDocentes() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Gestion de Docentes")
                        .version("1.0.0")
                        .description("API REST para realizar operaciones CRUD de docentes. "
                                + "Evaluacion de Laboratorio T2 - DAWI, desarrollada con Spring Boot, "
                                + "Spring Data JPA y MySQL.")
                        .contact(new Contact().name("Jessica Estremadoyro")))
                .servers(List.of(new Server()
                        .url("http://localhost:8080")
                        .description("Servidor Local")));
    }
}
