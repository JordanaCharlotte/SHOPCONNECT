package com.ShopConnect.Inventario.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// Configuracion para generar la documentacion Swagger/OpenAPI del microservicio de Inventario.
@Configuration
public class OpenApiConfig {

    // Define la configuracion principal de OpenAPI con la cabecera de la API.
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Inventario API - ShopConnect")
                        .version("1.0")
                        .description("")
                )
                .addServersItem(new Server().url("http://localhost:8081").description("Servidor de desarrollo"));
    }
}