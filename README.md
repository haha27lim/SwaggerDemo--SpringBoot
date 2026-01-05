# Spring Boot REST API Documentation using SpringDoc OpenAPI

# SpringDoc OpenAPI Library Overview
The springdoc-openapi java library helps to automate the generation of API documentation using spring boot projects. 

The springdoc-openapi java library provides integration between spring-boot and swagger-UI.

The springdoc-openapi java library automatically generates documentation in JSON/YAML and HTML format APIs. 

This library supports: 

- OpenAPI 3 
- Spring-boot v3 (Java 17 & Jakarta EE 9) 
- JSR-303, specifically for @NotNull, @Min, @Max, and @Size 
- Swagger-ui 
- OAuth 2

This is a community-based project, not maintained by the Spring Framework Contributors.

# Adding springdoc-openapi Maven dependency

The springdoc-openapi dependency provides integration between spring-boot and swagger-UI.

Add the below dependency to Spring Boot Maven project pom.xml:
# Adding springdoc-openapi Maven dependency

The springdoc-openapi dependency provides integration between spring-boot and swagger-UI.

Add the below dependency to Spring Boot Maven project:
```xml
<dependency>
    <groupId>org.springdoc</groupId>
    <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
    <version>3.0.1</version>
</dependency>
```xml

Next, run the Spring boot application and access the Swagger UI in the browser using the below URL:
http://localhost:8080/swagger-ui/index.html

# Finally run the Spring boot application and access the REST API documentation using below swagger URL:
http://localhost:8080/swagger-ui/index.html

# Next, use the below URL to generate API documentation in JSON format.
http://localhost:8080/v3/api-docs

This is how to generate REST API documentation using the SpringDoc OpenAPI library in Spring Boot 3 Applications.