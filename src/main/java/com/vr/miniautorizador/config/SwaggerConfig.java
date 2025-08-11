package com.vr.miniautorizador.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * Configuração do Swagger/OpenAPI para documentação da API
 * Gera automaticamente a documentação interativa da API REST
 */
@Configuration
public class SwaggerConfig {

    /**
     * Configuração principal do OpenAPI (Swagger)
     * Define informações gerais da API e configurações de segurança
     */
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("🏦 Mini Autorizador - API")
                        .description("""
                                ## 📋 Sobre a API
                                
                                Esta é uma API REST para autorização de transações de cartões de vale-refeição e vale-alimentação.
                                
                                ### 🎯 Principais Funcionalidades:
                                - ✅ Criar cartões com saldo inicial de R$ 500,00
                                - 💰 Consultar saldo dos cartões
                                - 🔄 Processar transações com validação completa
                                
                                ### 🔐 Autenticação:
                                Todas as operações (exceto página inicial) requerem autenticação HTTP Basic:
                                - **Usuário:** `username`
                                - **Senha:** `password`
                                
                                ### 🧪 Como Testar:
                                1. Clique no botão **"Authorize"** no topo da página
                                2. Digite as credenciais: autorizador / autorizador
                                3. Use os endpoints para criar cartões e fazer transações
                                
                                ### 📚 Documentação Completa:
                                Veja o arquivo README.md para mais detalhes sobre a arquitetura e exemplos de uso.
                                """)
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Equipe de Desenvolvimento")
                                .email("dev@vr.com.br")
                                .url("https://www.vr.com.br"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8084")
                                .description("Servidor de Desenvolvimento"),
                        new Server()
                                .url("http://localhost:8083")
                                .description("Servidor Alternativo")
                ))
                .addSecurityItem(new SecurityRequirement().addList("basicAuth"))
                .components(new Components()
                        .addSecuritySchemes("basicAuth",
                                new SecurityScheme()
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("basic")
                                        .description("Autenticação HTTP Basic - Use: autorizador / autorizador")));
    }
}