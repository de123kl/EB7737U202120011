package com.electromove.charging.platform.u202120011.shared.infrastructure.documentation.openapi.configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "ElectroMove Charging API",
                version = "1.0.0",
                description = "API for querying charging stations and registering charging sessions."),
        tags = {
                @Tag(name = "Charging Stations", description = "Read charging station availability."),
                @Tag(name = "Charging Sessions", description = "Register energy reservation sessions.")
        })
public class OpenApiConfiguration {
}
