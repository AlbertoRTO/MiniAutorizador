package com.vr.miniautorizador.card.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Resposta retornada após criar um cartão
 * Contém a senha e o número do cartão criado
 */
@Schema(description = "Resposta após criar um cartão")
public record CardResponse(
        @Schema(description = "Senha do cartão", example = "1234")
        String senha,
        
        @Schema(description = "Número do cartão criado", example = "6549873025634501")
        String numeroCartao
) {}


