#!/bin/bash

echo "========================================"
echo "    EXECUTANDO TESTES COM JACOCO"
echo "========================================"
echo

echo "🧪 Executando testes..."
mvn clean test

echo
echo "📊 Verificando cobertura..."
mvn jacoco:check

if [ $? -eq 0 ]; then
    echo
    echo "✅ SUCESSO! Todos os testes passaram e a cobertura está adequada!"
    echo
    echo "📈 Relatório de cobertura disponível em:"
    echo "target/site/jacoco/index.html"
    echo
    echo "🌐 Para visualizar o relatório no Linux/Mac:"
    echo "xdg-open target/site/jacoco/index.html  # Linux"
    echo "open target/site/jacoco/index.html      # Mac"
    echo
else
    echo
    echo "❌ FALHA! Verifique os testes ou a cobertura de código."
    echo
fi