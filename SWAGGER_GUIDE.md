# 📊 Guia do Swagger UI - Mini Autorizador

## 🎯 O que é o Swagger UI?

O Swagger UI é uma **interface web interativa** que permite testar e documentar APIs REST de forma visual e intuitiva. É a **maneira mais fácil** de usar nossa API!

## 🚀 Como Acessar

1. **Inicie a aplicação:**
   ```bash
   mvn spring-boot:run
   ```

2. **Abra seu navegador e acesse:**
   ```
   http://localhost:8085/swagger-ui.html
   ```

## 🔐 Como se Autenticar

**Importante:** A maioria dos endpoints requer autenticação!

1. Na página do Swagger, clique no botão **🔒 "Authorize"** (canto superior direito)
2. Na janela que abrir, digite:
   - **Username:** `username`
   - **Password:** `password`
3. Clique em **"Authorize"**
4. Clique em **"Close"**
5. ✅ Agora você está autenticado!

## 📋 Como Testar os Endpoints

### 🏠 Endpoints Públicos (sem autenticação)
- **GET /** - Página inicial
- **GET /status** - Status da aplicação

### 💳 Endpoints de Cartões

#### Criar um Cartão
1. Vá para a seção **"💳 Cartões"**
2. Clique em **"POST /cartoes"**
3. Clique em **"Try it out"**
4. Modifique o JSON de exemplo:
   ```json
   {
     "numeroCartao": "1234567890123456",
     "senha": "1234"
   }
   ```
5. Clique em **"Execute"**
6. Veja a resposta abaixo!

#### Consultar Saldo
1. Clique em **"GET /cartoes/{numeroCartao}"**
2. Clique em **"Try it out"**
3. Digite o número do cartão (ex: `1234567890123456`)
4. Clique em **"Execute"**

### 🔄 Endpoints de Transações

#### Processar uma Transação
1. Vá para a seção **"🔄 Transações"**
2. Clique em **"POST /transacoes"**
3. Clique em **"Try it out"**
4. Modifique o JSON:
   ```json
   {
     "numeroCartao": "1234567890123456",
     "senhaCartao": "1234",
     "valor": 50.00
   }
   ```
5. Clique em **"Execute"**

## 🎨 Recursos do Swagger UI

### ✨ Funcionalidades Principais
- **🧪 "Try it out"** - Testa endpoints diretamente
- **📝 Exemplos automáticos** - JSON pré-preenchidos
- **📊 Códigos de resposta** - Vê todos os possíveis retornos
- **🔍 Validação** - Mostra erros de formato
- **📚 Documentação** - Descrições detalhadas

### 🎯 Dicas Pro
- **Organize por tags** - Os endpoints estão organizados por categoria
- **Copie exemplos** - Use o botão "Copy" nos exemplos
- **Veja os modelos** - Role até o final para ver os esquemas dos dados
- **Teste cenários de erro** - Tente senhas erradas, valores inválidos, etc.

## 🔄 Fluxo de Teste Completo

Siga este fluxo para testar toda a aplicação:

### 1. Criar um Cartão
```
POST /cartoes
{
  "numeroCartao": "1111222233334444",
  "senha": "1234"
}
```
**Resultado esperado:** 201 Created

### 2. Verificar Saldo Inicial
```
GET /cartoes/1111222233334444
```
**Resultado esperado:** 200 OK, corpo: "500.00"

### 3. Fazer uma Transação
```
POST /transacoes
{
  "numeroCartao": "1111222233334444",
  "senhaCartao": "1234",
  "valor": 100.00
}
```
**Resultado esperado:** 201 Created, corpo: "OK"

### 4. Verificar Saldo Atualizado
```
GET /cartoes/1111222233334444
```
**Resultado esperado:** 200 OK, corpo: "400.00"

### 5. Testar Cenários de Erro

**Senha Errada:**
```
POST /transacoes
{
  "numeroCartao": "1111222233334444",
  "senhaCartao": "9999",
  "valor": 10.00
}
```
**Resultado esperado:** 422 Unprocessable Entity, corpo: "SENHA_INVALIDA"

**Saldo Insuficiente:**
```
POST /transacoes
{
  "numeroCartao": "1111222233334444",
  "senhaCartao": "1234",
  "valor": 1000.00
}
```
**Resultado esperado:** 422 Unprocessable Entity, corpo: "SALDO_INSUFICIENTE"

## 🐛 Solucionando Problemas

### Problema: "401 Unauthorized"
- **Solução:** Clique em "Authorize" e digite as credenciais corretas

### Problema: "404 Not Found" ao acessar Swagger
- **Solução:** Verifique se a aplicação está rodando na porta 8084

### Problema: Exemplos não aparecem
- **Solução:** Atualize a página do navegador (F5)

### Problema: Botão "Try it out" não funciona
- **Solução:** Verifique se o JavaScript está habilitado no navegador

## 🎉 Vantagens do Swagger UI

### 👥 Para Desenvolvedores
- ✅ Testa APIs sem ferramentas externas
- ✅ Vê documentação sempre atualizada
- ✅ Entende rapidamente os contratos
- ✅ Valida dados automaticamente

### 👨‍💼 Para Não-Desenvolvedores
- ✅ Interface visual intuitiva
- ✅ Não precisa conhecer comandos curl
- ✅ Testa cenários reais facilmente
- ✅ Vê exemplos práticos de uso

### 🚀 Para Demonstrações
- ✅ Mostra a API funcionando ao vivo
- ✅ Explica funcionalidades visualmente
- ✅ Permite testes interativos
- ✅ Documenta automaticamente

---

**💡 Dica Final:** O Swagger UI é a forma mais rápida e fácil de entender e testar nossa API. Use-o sempre que quiser explorar as funcionalidades do Mini Autorizador!