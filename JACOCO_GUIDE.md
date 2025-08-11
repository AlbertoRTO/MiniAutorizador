# 📊 Guia do JaCoCo - Cobertura de Testes

## 🎯 O que é o JaCoCo?

O **JaCoCo** (Java Code Coverage) é uma ferramenta que mede a **cobertura de testes** do código Java. Ele mostra quais linhas do código foram executadas durante os testes, ajudando a identificar áreas não testadas.

## 🚀 Como Usar

### 1. Executar Testes com Cobertura

```bash
# Executa testes e gera relatório de cobertura
mvn clean test

# OU executa verificação completa (inclui verificação de cobertura mínima)
mvn clean verify
```

### 2. Scripts Pré-configurados

**Windows:**
```bash
run-tests-with-coverage.bat
```

**Linux/Mac:**
```bash
chmod +x run-tests-with-coverage.sh
./run-tests-with-coverage.sh
```

### 3. Verificar apenas Cobertura (sem executar testes)

```bash
mvn jacoco:check
```

## 📈 Visualizar Relatórios

### 🌐 Relatório HTML (Recomendado)
```
target/site/jacoco/index.html
```

**Como abrir:**
- **Windows:** Duplo-clique no arquivo ou `start target/site/jacoco/index.html`
- **Linux:** `xdg-open target/site/jacoco/index.html`
- **Mac:** `open target/site/jacoco/index.html`

### 📄 Outros Formatos
- **XML:** `target/site/jacoco/jacoco.xml` (para integração CI/CD)
- **CSV:** `target/site/jacoco/jacoco.csv` (para análise em planilhas)

## 🎨 Entendendo o Relatório

### 📊 Métricas Principais

| Métrica | Descrição | Cor |
|---------|-----------|-----|
| **Instructions** | Bytecode executado | 🟢 Verde = Executado<br>🔴 Vermelho = Não executado |
| **Branches** | Condicionais (if, switch) | 🟢 Verde = Ambos os caminhos<br>🟡 Amarelo = Um caminho<br>🔴 Vermelho = Nenhum caminho |
| **Lines** | Linhas de código | 🟢 Verde = Executada<br>🔴 Vermelho = Não executada |
| **Methods** | Métodos | 🟢 Verde = Executado<br>🔴 Vermelho = Não executado |
| **Classes** | Classes | 🟢 Verde = Pelo menos um método executado |

### 🔍 Como Ler o Relatório

1. **Página Principal** - Visão geral da cobertura de todo o projeto
2. **Por Pacote** - Cobertura de cada pacote
3. **Por Classe** - Cobertura de cada classe
4. **Por Método** - Cobertura de cada método
5. **Código Fonte** - Visualização linha por linha com cores

### 🎯 Barras de Cobertura
- **Verde** 🟢 - Alta cobertura (boa)
- **Amarelo** 🟡 - Cobertura média (atenção)
- **Vermelho** 🔴 - Baixa cobertura (precisa melhorar)

## ⚙️ Configuração Atual

### 📋 Critérios de Cobertura Mínima
- **Instruções:** 70%
- **Branches:** 60%

### 🚫 Classes Excluídas
- Classes de configuração (`**/config/**`)
- DTOs (`**/dto/**`)
- Classe principal (`MiniAutorizadorApplication`)

### 🎯 Classes Analisadas
- Controllers (CardController, TransactionController, HomeController)
- Services (CardService)
- Domain models (Card)

## 📚 Interpretando Resultados

### ✅ Cobertura Boa (80%+)
```
Instructions: 85%
Branches: 78%
Lines: 90%
```
**Significado:** Código bem testado, baixo risco de bugs não detectados.

### ⚠️ Cobertura Média (60-80%)
```
Instructions: 72%
Branches: 65%
Lines: 75%
```
**Significado:** Cobertura aceitável, mas há espaço para melhorias.

### ❌ Cobertura Baixa (<60%)
```
Instructions: 45%
Branches: 30%
Lines: 50%
```
**Significado:** Muitas partes do código não são testadas. Risco alto de bugs.

## 🛠️ Melhorando a Cobertura

### 1. Identificar Código Não Testado
- Abra o relatório HTML
- Procure linhas vermelhas
- Foque em métodos com 0% de cobertura

### 2. Criar Testes para Cenários Faltantes
```java
@Test
void deveRejeitarTransacaoComSaldoInsuficiente() {
    // Teste que cobre o branch de saldo insuficiente
}

@Test
void deveRejeitarTransacaoComSenhaIncorreta() {
    // Teste que cobre o branch de senha incorreta
}
```

### 3. Focar em Branches
- Teste todos os caminhos de `if/else`
- Teste casos de sucesso E erro
- Teste validações e regras de negócio

## 🔧 Comandos Úteis

### 📊 Gerar apenas Relatório
```bash
mvn jacoco:report
```

### 🧪 Executar Testes + Relatório
```bash
mvn clean test
```

### ✅ Verificar Cobertura Mínima
```bash
mvn jacoco:check
```

### 🏗️ Build Completo com Verificação
```bash
mvn clean verify
```

### 📁 Limpar Relatórios Antigos
```bash
mvn clean
```

## 🚀 Integração CI/CD

### 📄 Arquivo de Relatório para CI
```xml
target/site/jacoco/jacoco.xml
```

### 🔧 Configuração para GitHub Actions
```yaml
- name: Generate JaCoCo Badge
  uses: cicirello/jacoco-badge-generator@v2
  with:
    jacoco-csv-file: target/site/jacoco/jacoco.csv
```

## 💡 Dicas e Boas Práticas

### ✅ Boas Práticas
- **Meta realista:** Comece com 70%, melhore gradualmente
- **Foque na qualidade:** Cobertura alta ≠ testes bons
- **Teste cenários reais:** Casos de uso importantes
- **Mantenha atualizado:** Execute a cada mudança no código

### ❌ Armadilhas a Evitar
- **Não persiga 100%:** Nem sempre é necessário
- **Não ignore branches:** Cobertura de linha não é tudo
- **Não teste apenas o "happy path":** Teste cenários de erro
- **Não exclua classes importantes:** DTOs simples ok, lógica de negócio não

### 🎯 Quando a Cobertura é Suficiente?
- **Crítico (>90%):** Lógica de negócio, cálculos, segurança
- **Importante (>80%):** Controllers, services principais
- **Normal (>70%):** Utilitários, helpers
- **Opcional (<70%):** DTOs, configurações, getters/setters

## 🐛 Troubleshooting

### Problema: Não gera relatório
**Solução:** Execute `mvn clean test` (não apenas `mvn test`)

### Problema: Classes não aparecem
**Solução:** Verifique se as classes estão sendo excluídas na configuração

### Problema: Cobertura 0%
**Solução:** Verifique se os testes estão sendo executados com sucesso

### Problema: Branch coverage baixo
**Solução:** Adicione testes para todos os caminhos de if/else, try/catch

---

**💡 Lembre-se:** JaCoCo mede se o código foi executado, mas não se foi testado corretamente. Cobertura alta + testes bem escritos = código confiável!