package org.project.event_managment.config;


import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI apiGatewayOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Event Service")
                        .description("Microservice events ")
                        .version("1.0.0"))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8085")
                                .description("Development Server")
                ));
    }
}
