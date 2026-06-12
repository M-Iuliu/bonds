package com.emanuel.investing.bonds_assistant;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.servers.Server;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
@SecurityScheme(
        name = "bearerAuth",
        type = SecuritySchemeType.HTTP,
        scheme = "bearer",
        bearerFormat = "JWT",
        description = "Bearer JWT token authentication (enable when endpoints are protected)."
)
@OpenAPIDefinition(
		info = @Info(
				title = "Bonds Assistant API",
				version = "v1",
				description = "Microservice for creating, accessing, maintaining, and updating bond records. " +
						"The backend validates incoming financial data, enforces bond domain rules, computes pricing metrics " +
						"such as accrued interest, dirty price, and yield indicators, and provides a reliable data foundation " +
						"for identifying opportunities with a strong risk/yield profile.",
				contact = @Contact(
						name = "Bonds Assistant Maintainer",
						email = "maintainer@local.dev"
				),
				license = @License(
						name = "Proprietary - Personal Use",
						url = "https://example.local/license"
				)
		),
		servers = {
				@Server(description = "Local development", url = "http://localhost:8080"),
				@Server(description = "Local debug", url = "http://127.0.0.1:8080")
		}
)
public class BondsAssistantApplication {

	public static void main(String[] args) {
		SpringApplication.run(BondsAssistantApplication.class, args);
	}

}
