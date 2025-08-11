package com.vr.miniautorizador;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador para a página inicial da aplicação
 * Fornece informações básicas sobre a API
 */
@RestController
public class HomeController {

    /**
     * Endpoint raiz da aplicação
     * Retorna informações sobre como usar a API
     */
    @GetMapping("/")
    public String home() {
        return """
            🏦 Mini Autorizador - VR Benefícios
            
            Esta é uma API REST para autorização de transações de cartões.
            
            📡 Endpoints disponíveis:
            
            🔐 Autenticação: Basic Auth
            Usuário: username
            Senha: password
            
            📋 Operações:
            
            1️⃣ Criar Cartão:
               POST /cartoes
               Body: {"numeroCartao": "1234567890123456", "senha": "1234"}
            
            2️⃣ Consultar Saldo:
               GET /cartoes/{numeroCartao}
            
            3️⃣ Realizar Transação:
               POST /transacoes
               Body: {"numeroCartao": "1234567890123456", "senhaCartao": "1234", "valor": 10.00}
            
            💡 Exemplo com curl:
            curl -X POST http://localhost:8084/cartoes \\
              -u autorizador:autorizador \\
              -H "Content-Type: application/json" \\
              -d '{"numeroCartao": "1234567890123456", "senha": "1234"}'
            
            📊 Documentação interativa: /swagger-ui.html
            📚 Documentação completa no README.md
            """;
    }

    /**
     * Endpoint de status da aplicação
     * Retorna informações sobre o estado da aplicação
     */
    @GetMapping("/status")
    public String status() {
        return """
            ✅ Mini Autorizador está funcionando!
            
            🔧 Configurações:
            - Porta: 8084
            - Banco de dados: H2 em memória
            - Autenticação: HTTP Basic
            - Usuário: username / Senha: password
            - Swagger UI: /swagger-ui.html
            
            🧪 Para testar, use os endpoints:
            - POST /cartoes (criar cartão)
            - GET /cartoes/{numero} (consultar saldo)
            - POST /transacoes (fazer transação)
            """;
    }
}