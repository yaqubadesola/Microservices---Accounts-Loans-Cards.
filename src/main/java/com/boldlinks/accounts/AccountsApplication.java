package com.boldlinks.accounts;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing(auditorAwareRef = "auditAwareImpl")
@OpenAPIDefinition(
		info = @Info(
				title = "Accounts microservice REST API Documentation",
				description = "Switch Micro-finance Bank -  Accounts microservice REST API Documentation",
				version = "v1",
				contact = @Contact(
						name = "Raheem Yaqub",
						email = "yaqub.adesola.com",
						url = "https://www.switchmfb.com.com"
				),
				license = @License(
						name = "Apache 2.0",
						url = "https://www.switchmfb.com.com"
				)
		),
		externalDocs = @ExternalDocumentation(
				description =  "Switch Micro-finance Bank - Accounts microservice REST API Documentation",
				url = "https://www.switchmfb.com/swagger-ui.html"
		)
)
public class AccountsApplication {

	public static void main(String[] args) {
		SpringApplication.run(AccountsApplication.class, args);
	}

}
