# 🧪 Exemplos de Uso - Mini Autorizador

## 🔧 Configuração
- **URL Base:** http://localhost:8083
- **Autenticação:** HTTP Basic
- **Usuário:** `autorizador`
- **Senha:** `autorizador`

## 📋 Exemplos com curl

### 1. 🏠 Página Inicial (sem autenticação)
```bash
curl http://localhost:8083/
```

### 2. 📊 Status da Aplicação (sem autenticação)
```bash
curl http://localhost:8083/status
```

### 3. 💳 Criar um Cartão
```bash
curl -X POST http://localhost:8083/cartoes \
  -u autorizador:autorizador \
  -H "Content-Type: application/json" \
  -d '{
    "numeroCartao": "1234567890123456",
    "senha": "1234"
  }'
```

**Resposta esperada (201 Created):**
```json
{
  "senha": "1234",
  "numeroCartao": "1234567890123456"
}
```

### 4. 💰 Consultar Saldo
```bash
curl http://localhost:8083/cartoes/1234567890123456 \
  -u autorizador:autorizador
```

**Resposta esperada (200 OK):**
```
500.00
```

### 5. 🔄 Realizar uma Transação
```bash
curl -X POST http://localhost:8083/transacoes \
  -u autorizador:autorizador \
  -H "Content-Type: application/json" \
  -d '{
    "numeroCartao": "1234567890123456",
    "senhaCartao": "1234",
    "valor": 50.00
  }'
```

**Resposta esperada (201 Created):**
```
OK
```

### 6. 🔍 Consultar Saldo Após Transação
```bash
curl http://localhost:8083/cartoes/1234567890123456 \
  -u autorizador:autorizador
```

**Resposta esperada (200 OK):**
```
450.00
```

## 🚫 Exemplos de Cenários de Erro

### 1. Transação com Saldo Insuficiente
```bash
curl -X POST http://localhost:8083/transacoes \
  -u autorizador:autorizador \
  -H "Content-Type: application/json" \
  -d '{
    "numeroCartao": "1234567890123456",
    "senhaCartao": "1234",
    "valor": 1000.00
  }'
```

**Resposta esperada (422 Unprocessable Entity):**
```
SALDO_INSUFICIENTE
```

### 2. Transação com Senha Inválida
```bash
curl -X POST http://localhost:8083/transacoes \
  -u autorizador:autorizador \
  -H "Content-Type: application/json" \
  -d '{
    "numeroCartao": "1234567890123456",
    "senhaCartao": "9999",
    "valor": 10.00
  }'
```

**Resposta esperada (422 Unprocessable Entity):**
```
SENHA_INVALIDA
```

### 3. Transação com Cartão Inexistente
```bash
curl -X POST http://localhost:8083/transacoes \
  -u autorizador:autorizador \
  -H "Content-Type: application/json" \
  -d '{
    "numeroCartao": "0000000000000000",
    "senhaCartao": "1234",
    "valor": 10.00
  }'
```

**Resposta esperada (422 Unprocessable Entity):**
```
CARTAO_INEXISTENTE
```

### 4. Consultar Saldo de Cartão Inexistente
```bash
curl http://localhost:8083/cartoes/0000000000000000 \
  -u autorizador:autorizador
```

**Resposta esperada (404 Not Found):**
```
(sem corpo na resposta)
```

### 5. Criar Cartão Duplicado
```bash
# Primeiro, crie um cartão
curl -X POST http://localhost:8083/cartoes \
  -u autorizador:autorizador \
  -H "Content-Type: application/json" \
  -d '{
    "numeroCartao": "5555666677778888",
    "senha": "1234"
  }'

# Tente criar o mesmo cartão novamente
curl -X POST http://localhost:8083/cartoes \
  -u autorizador:autorizador \
  -H "Content-Type: application/json" \
  -d '{
    "numeroCartao": "5555666677778888",
    "senha": "1234"
  }'
```

**Resposta esperada (422 Unprocessable Entity):**
```json
{
  "senha": "1234",
  "numeroCartao": "5555666677778888"
}
```

## 🔗 Testando com Postman ou Insomnia

### Configuração de Autenticação
1. Tipo: **Basic Auth**
2. Username: `autorizador`
3. Password: `autorizador`

### Headers para requisições POST
- `Content-Type: application/json`

## 💡 Sequência Completa de Testes

Execute os comandos na ordem para testar o fluxo completo:

```bash
# 1. Verificar se a aplicação está rodando
curl http://localhost:8083/status

# 2. Criar um cartão
curl -X POST http://localhost:8083/cartoes \
  -u autorizador:autorizador \
  -H "Content-Type: application/json" \
  -d '{"numeroCartao": "1111222233334444", "senha": "1234"}'

# 3. Verificar saldo inicial
curl http://localhost:8083/cartoes/1111222233334444 \
  -u autorizador:autorizador

# 4. Fazer uma transação
curl -X POST http://localhost:8083/transacoes \
  -u autorizador:autorizador \
  -H "Content-Type: application/json" \
  -d '{"numeroCartao": "1111222233334444", "senhaCartao": "1234", "valor": 100.00}'

# 5. Verificar saldo após transação
curl http://localhost:8083/cartoes/1111222233334444 \
  -u autorizador:autorizador

# 6. Tentar transação com saldo insuficiente
curl -X POST http://localhost:8083/transacoes \
  -u autorizador:autorizador \
  -H "Content-Type: application/json" \
  -d '{"numeroCartao": "1111222233334444", "senhaCartao": "1234", "valor": 500.00}'
```

## 🐛 Solucionando Problemas

### Erro 401 (Unauthorized)
- Verifique se está usando as credenciais corretas: `autorizador` / `autorizador`
- Certifique-se de estar usando HTTP Basic Auth

### Erro 404 (Not Found)
- Verifique se a URL está correta
- Certifique-se de que a aplicação está rodando na porta 8083

### Erro 405 (Method Not Allowed)
- Verifique se está usando o método HTTP correto (GET, POST)
- Para criar cartões e transações, use POST
- Para consultar saldo, use GET

### Aplicação não inicia
- Execute: `mvn clean compile` e depois `mvn spring-boot:run`
- Verifique se a porta 8083 não está sendo usada por outro processo