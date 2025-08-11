package com.vr.miniautorizador.transaction.api.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Dados necessários para processar uma transação
 * numeroCartao: número do cartão
 * senhaCartao: senha do cartão
 * valor: valor da transação (deve ser maior que zero)
 */
@Schema(description = "Dados para processar uma transação")
public record TransactionRequest(
        @Schema(
                description = "Número do cartão", 
                example = "6549873025634501"
        )
        @NotBlank String numeroCartao,
        
        @Schema(
                description = "Senha do cartão", 
                example = "1234"
        )
        @NotBlank String senhaCartao,
        
        @Schema(
                description = "Valor da transação (deve ser maior que zero)", 
                example = "10.00",
                minimum = "0.01"
        )
        @NotNull @DecimalMin(value = "0.00", inclusive = false) BigDecimal valor
) {}


