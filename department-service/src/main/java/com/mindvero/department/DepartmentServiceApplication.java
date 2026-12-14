package com.mindvero.department;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;

@OpenAPIDefinition(
		info=@Info(
				title = "Department service REST API",
				description = "Department service REST API documentation", 
				version = "v1.0",
				contact = @Contact (
						name = "Hitesh Lahad",
						email  = "hitesh.lahad@gmail.com",
						url = "http:localhost//8081"
						),
				license = @License(
						name = "Apache 2.0",
						url = "http:localhost//8081"
						)
				),
		externalDocs = @ExternalDocumentation(
				description = "Department service docs",
				url = "http:localhost//8081"
				)
		)

@SpringBootApplication
public class DepartmentServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(DepartmentServiceApplication.class, args);
	}

}
