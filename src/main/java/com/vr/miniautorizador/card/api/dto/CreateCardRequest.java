package com.vr.miniautorizador.card.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Dados necessários para criar um novo cartão
 * numeroCartao: número do cartão (4 a 19 caracteres)
 * senha: senha do cartão (4 a 32 caracteres)
 */
@Schema(description = "Dados para criar um novo cartão")
public record CreateCardRequest(
        @Schema(
                description = "Número do cartão", 
                example = "6549873025634501",
                minLength = 4,
                maxLength = 19
        )
        @NotBlank @Size(min = 4, max = 19) String numeroCartao,
        
        @Schema(
                description = "Senha do cartão", 
                example = "1234",
                minLength = 4,
                maxLength = 32
        )
        @NotBlank @Size(min = 4, max = 32) String senha
) {}


