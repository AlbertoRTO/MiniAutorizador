# Mini Autorizador - Versão Simplificada e Didática

## 📋 Sobre o Projeto

Este é um **mini-autorizador de cartões** desenvolvido em Java com Spring Boot. O sistema simula o processamento de transações de cartões, aplicando regras de autorização simples e claras.

### 🎯 Objetivos
- Criar uma aplicação **fácil de entender** para qualquer pessoa
- Demonstrar conceitos básicos de autorização de transações
- Seguir boas práticas de desenvolvimento com código limpo

## 🏗️ Arquitetura Simples

A aplicação segue uma arquitetura em camadas clara:

```
📁 src/main/java/com/vr/miniautorizador/
├── 📄 MiniAutorizadorApplication.java    # Classe principal
├── 📁 card/                              # Tudo relacionado a cartões
│   ├── 📁 api/                          # Controllers (recebem requisições)
│   │   ├── 📄 CardController.java
│   │   └── 📁 dto/                      # Objetos para receber/enviar dados
│   ├── 📁 domain/                       # Regras de negócio
│   │   └── 📄 Card.java                 # Modelo do cartão
│   ├── 📁 repository/                   # Acesso ao banco de dados
│   │   └── 📄 CardRepository.java
│   └── 📁 service/                      # Lógica de negócio
│       └── 📄 CardService.java
├── 📁 transaction/                       # Tudo relacionado a transações
│   └── 📁 api/
│       ├── 📄 TransactionController.java
│       └── 📁 dto/
└── 📁 config/                           # Configurações
    └── 📄 SecurityConfig.java           # Segurança da aplicação
```

## 🧠 Como Funciona

### 1. Cartões
- Todo cartão criado começa com **R$ 500,00** de saldo
- Cada cartão tem um número único e uma senha
- O saldo pode ser consultado e é atualizado a cada transação

### 2. Transações
O sistema verifica 3 regras simples antes de aprovar uma transação:

✅ **O cartão existe?**
✅ **A senha está correta?**
✅ **Há saldo suficiente?**

Se alguma regra falhar, a transação é rejeitada com uma mensagem clara.

## 🚀 Como Executar

### Pré-requisitos
- Java 17+
- Maven 3.6+

### Executando a Aplicação
```bash
# Clone o repositório
git clone <url-do-repositorio>
cd mini-autorizador

# Execute a aplicação
mvn spring-boot:run
```

A aplicação estará disponível em: `http://localhost:8084`

**🎯 Acessos Principais:**
- **API REST:** http://localhost:8084
- **Swagger UI:** http://localhost:8084/swagger-ui.html
- **Página inicial:** http://localhost:8084/
- **Status:** http://localhost:8084/status

### Executando os Testes
```bash
mvn test
```

## 🔧 Configurações

### Banco de Dados
- **H2 em memória** (dados são perdidos quando a aplicação para)
- Configuração automática - não precisa instalar nada
- Para ver os dados: http://localhost:8080/h2-console
  - URL: `jdbc:h2:mem:mini_autorizador`
  - Usuário: `sa`
  - Senha: (vazio)

### Autenticação
- **Usuário:** `autorizador`
- **Senha:** `autorizador`
- Todas as requisições precisam de autenticação HTTP Basic

## 📡 Como Usar a API

### 1. Criar um Cartão
```bash
curl -X POST http://localhost:8080/cartoes \
  -u username:password \
  -H "Content-Type: application/json" \
  -d '{
    "numeroCartao": "6549873025634501",
    "senha": "1234"
  }'
```

**Resposta (201 - Criado):**
```json
{
  "senha": "1234",
  "numeroCartao": "6549873025634501"
}
```

### 2. Consultar Saldo
```bash
curl -X GET http://localhost:8080/cartoes/6549873025634501 \
  -u username:password
```

**Resposta (200 - OK):**
```
500.00
```

### 3. Fazer uma Transação
```bash
curl -X POST http://localhost:8080/transacoes \
  -u username:password \
  -H "Content-Type: application/json" \
  -d '{
    "numeroCartao": "6549873025634501",
    "senhaCartao": "1234",
    "valor": 10.00
  }'
```

**Resposta (201 - Autorizada):**
```
OK
```

**Ou (422 - Rejeitada):**
```
SALDO_INSUFICIENTE
```
```
SENHA_INVALIDA
```
```
CARTAO_INEXISTENTE
```

## 🎨 Decisões de Design

### Por que Usamos Nomes em Inglês?
- **Classes principais** em inglês (padrão da comunidade Java)
- **Comentários e documentação** em português (para facilitar compreensão)
- **Métodos** com nomes descritivos que qualquer pessoa entende

### Por que H2 em Memória?
- **Simplicidade**: não precisa configurar banco
- **Testes**: cada execução começa limpa
- **Demonstração**: foco na lógica, não na infraestrutura

### Por que HTTP Basic?
- **Simplicidade**: atende ao requisito sem complexidade
- **Demonstração**: foca na regra de negócio
- **Padrão**: amplamente suportado por ferramentas

## 🧪 Estrutura de Testes

Os testes cobrem:
- ✅ Criação de cartões (sucesso e duplicata)
- ✅ Consulta de saldo (cartão existente e inexistente)
- ✅ Transações (todas as regras de validação)
- ✅ Cenários de erro

## 📚 Conceitos Demonstrados

### Orientação a Objetos
- **Encapsulamento**: Card esconde sua lógica interna
- **Responsabilidade única**: cada classe tem uma função clara
- **Métodos descritivos**: `temSaldoSuficiente()`, `senhaCorreta()`

### Spring Boot
- **Injeção de dependência**: controllers recebem services
- **JPA/Hibernate**: mapeamento objeto-relacional
- **REST controllers**: endpoints bem definidos
- **Validation**: validação automática de dados

### Boas Práticas
- **Records**: DTOs imutáveis e limpos
- **Optional**: tratamento de valores que podem não existir
- **Transações**: consistência de dados
- **Comentários explicativos**: código autodocumentado

## 🚨 Limitações Conhecidas

### Segurança
- Senhas armazenadas em texto simples (para atender contrato da API)
- Em produção: use hash da senha e não a retorne na resposta

### Concorrência
- Sem tratamento específico para transações simultâneas
- Para produção: considere `@Version` para controle otimista

### Persistência
- Dados perdidos ao reiniciar (H2 em memória)
- Para produção: use banco persistente

## 🎯 Conclusão

Este projeto demonstra:
- ✅ **Código limpo e legível**
- ✅ **Arquitetura simples mas bem estruturada**
- ✅ **Testes automatizados**
- ✅ **Documentação clara**
- ✅ **Atendimento aos contratos da API**

O foco foi criar uma aplicação que **qualquer pessoa pode entender**, desde um desenvolvedor experiente até alguém que está aprendendo programação.

---

**Tecnologias:** Java 17, Spring Boot 3, H2 Database, Maven, JUnit
**Autor:** [Alberto R Batista]
**Data:** 09/08/2025