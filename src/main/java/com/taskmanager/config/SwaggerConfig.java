package com.taskmanager.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Task Management System API",
                version = "1.0.0",
                description = "Production-grade Task Tracking & Team Collaboration Backend System",
                contact = @Contact(
                        name = "Task Management Team",
                        email = "support@taskmanagement.com"
                )
        ),
        servers = {
                @Server(
                        url = "http://localhost:8080/api",
                        description = "Development Server"
                ),
                @Server(
                        url = "https://api.taskmanagement.com/api",
                        description = "Production Server"
                )
        }
)
@SecurityScheme(
        name = "Bearer Authentication",
        type = SecuritySchemeType.HTTP,
        scheme = "bearer",
        bearerFormat = "JWT",
        description = "Enter your bearer token in the format **Bearer &lt;token&gt;**",
        in = SecuritySchemeIn.HEADER
)
public class SwaggerConfig {
}
