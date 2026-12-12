package br.com.mses.adapters.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {
    

     @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("JSN Lab E-Commerce Order API")
                        .version("1.0.0")
                        .description("API para gerenciamento de pedidos e eventos Kafka")
                        .contact(new Contact()
                                .name("Equipe Muniz Soares Engenharia de Software")
                                .email("suporte@mses.com.br")
                                .url("https://mses.com.br")))
                .externalDocs(new ExternalDocumentation()
                        .description("Documentação completa")
                        .url("https://mses.com.br/docs"));
    }
}
