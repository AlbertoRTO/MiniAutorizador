package com.vr.miniautorizador.transaction.api;

import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vr.miniautorizador.card.domain.Card;
import com.vr.miniautorizador.card.service.CardService;
import com.vr.miniautorizador.transaction.api.dto.TransactionRequest;

import jakarta.validation.Valid;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

/**
 * Controlador REST para processar transações
 * Responsável por autorizar ou rejeitar transações com base nas regras de negócio
 */
@RestController
@RequestMapping("/transacoes")
@Tag(name = "🔄 Transações", description = "Operações para processar transações de cartões")
@SecurityRequirement(name = "basicAuth")
public class TransactionController {

    private final CardService cardService;

    public TransactionController(CardService cardService) {
        this.cardService = cardService;
    }

    /**
     * Processa uma transação verificando as regras de autorização:
     * 1. O cartão deve existir
     * 2. A senha deve estar correta
     * 3. Deve haver saldo suficiente
     * 
     * Retorna 201 (Created) se a transação foi autorizada
     * Retorna 422 (Unprocessable Entity) com o motivo da rejeição
     */
    @Operation(
            summary = "Processar transação",
            description = "Processa uma transação verificando as regras de autorização: " +
                          "1. O cartão deve existir; " +
                          "2. A senha deve estar correta; " +
                          "3. Deve haver saldo suficiente. " +
                          "Se todas as regras passarem, a transação é autorizada e o saldo é debitado."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201", 
                    description = "Transação autorizada com sucesso",
                    content = @Content(
                            mediaType = "text/plain",
                            examples = @ExampleObject(value = "OK")
                    )
            ),
            @ApiResponse(
                    responseCode = "422", 
                    description = "Transação rejeitada",
                    content = @Content(
                            mediaType = "text/plain",
                            examples = {
                                    @ExampleObject(name = "Saldo insuficiente", value = "SALDO_INSUFICIENTE"),
                                    @ExampleObject(name = "Senha inválida", value = "SENHA_INVALIDA"),
                                    @ExampleObject(name = "Cartão inexistente", value = "CARTAO_INEXISTENTE")
                            }
                    )
            ),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "401", description = "Não autorizado - verifique as credenciais")
    })
    @PostMapping
    @Transactional
    public ResponseEntity<String> processarTransacao(
            @Parameter(
                    description = "Dados da transação", 
                    required = true,
                    schema = @Schema(implementation = TransactionRequest.class)
            )
            @Valid @RequestBody TransactionRequest request) {
        // Verifica se o cartão existe
        Optional<Card> cartaoOptional = cardService.buscarPorNumero(request.numeroCartao());
        if (cartaoOptional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body("CARTAO_INEXISTENTE");
        }
        
        Card cartao = cartaoOptional.get();
        
        // Verifica se a senha está correta
        if (!cartao.senhaCorreta(request.senhaCartao())) {
            return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body("SENHA_INVALIDA");
        }
        
        // Verifica se há saldo suficiente
        if (!cartao.temSaldoSuficiente(request.valor())) {
            return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body("SALDO_INSUFICIENTE");
        }
        
        // Debita o valor e autoriza a transação
        cardService.debitar(cartao.getNumeroCartao(), request.valor());
        return ResponseEntity.status(HttpStatus.CREATED).body("OK");
    }
}


