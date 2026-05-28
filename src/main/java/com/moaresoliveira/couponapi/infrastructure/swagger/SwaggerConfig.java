package com.moaresoliveira.couponapi.infrastructure.swagger;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(

        info = @Info(
                title = "Coupon API",
                version = "1.0.0",
                description = """
                        API para gerenciamento de cupons.

                        Funcionalidades:
                        - Criação de cupons
                        - Consulta de cupons
                        - Soft delete
                        - Controle de expiração
                        """,

                contact = @Contact(
                        name = "Moares Oliveira",
                        email = "moaresoliveira@gmail.com"
                )
        ),
        servers = {
                @Server(
                        url = "http://localhost:8080",
                        description = "Local environment"
                )
        }
)
public class SwaggerConfig {
}
