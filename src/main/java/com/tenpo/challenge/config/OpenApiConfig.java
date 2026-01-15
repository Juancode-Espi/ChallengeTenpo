package com.tenpo.challenge.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.*;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Challenge Backend API",
                version = "1.0.0",
                description = "API para cálculo con porcentaje dinámico y consulta de historial. "
                        + "Incluye caché del porcentaje (30 min) con fallback al último valor disponible y logging asíncrono a PostgreSQL.",
                contact = @Contact(name = "Equipo Backend"),
                license = @License(name = "Proprietary")
        ),
        servers = {
                @Server(url = "http://localhost:8080", description = "Local / Docker")
        }
)
public class OpenApiConfig {}
