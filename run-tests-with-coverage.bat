@echo off
echo ========================================
echo    EXECUTANDO TESTES COM JACOCO
echo ========================================
echo.

echo 🧪 Executando testes...
mvn clean test

echo.
echo 📊 Verificando cobertura...
mvn jacoco:check

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ✅ SUCESSO! Todos os testes passaram e a cobertura está adequada!
    echo.
    echo 📈 Relatório de cobertura disponível em:
    echo target/site/jacoco/index.html
    echo.
    echo 🌐 Para visualizar o relatório, abra o arquivo no navegador:
    echo start target/site/jacoco/index.html
    echo.
    pause
) else (
    echo.
    echo ❌ FALHA! Verifique os testes ou a cobertura de código.
    echo.
    pause
)