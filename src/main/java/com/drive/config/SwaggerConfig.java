package com.drive.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI driveOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Drive Backend API")
                        .description("Google Drive like backend system")
                        .version("1.0"));
    }
}
