package com.senai.backend.gerente;

import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

@Configuration
@OpenAPIDefinition(
    info = @Info(
        title = "teste gerente",
        version = "1.0",
        description = "Gerente"
    )
)
public class Swagger {

}