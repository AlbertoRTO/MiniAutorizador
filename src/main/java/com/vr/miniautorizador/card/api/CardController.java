package com.vr.miniautorizador.card.api;

import java.math.RoundingMode;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vr.miniautorizador.card.api.dto.CardResponse;
import com.vr.miniautorizador.card.api.dto.CreateCardRequest;
import com.vr.miniautorizador.card.domain.Card;
import com.vr.miniautorizador.card.service.CardService;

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
 * Controlador REST para gerenciar cartões
 * Responsável por criar cartões e consultar saldos
 */
@RestController
@RequestMapping("/cartoes")
@Tag(name = "💳 Cartões", description = "Operações para gerenciar cartões")
@SecurityRequirement(name = "basicAuth")
public class CardController {

    private final CardService cardService;

    public CardController(CardService cardService) {
        this.cardService = cardService;
    }

    /**
     * Cria um novo cartão com saldo inicial de R$ 500,00
     * Retorna 201 (Created) se o cartão foi criado com sucesso
     * Retorna 422 (Unprocessable Entity) se o cartão já existe
     */
    @Operation(
            summary = "Criar novo cartão",
            description = "Cria um novo cartão com saldo inicial de R$ 500,00. Se o cartão já existir, retorna os dados do cartão existente."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201", 
                    description = "Cartão criado com sucesso",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = CardResponse.class),
                            examples = @ExampleObject(
                                    value = "{\"senha\":\"1234\",\"numeroCartao\":\"6549873025634501\"}"
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "422", 
                    description = "Cartão já existe",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = CardResponse.class),
                            examples = @ExampleObject(
                                    value = "{\"senha\":\"1234\",\"numeroCartao\":\"6549873025634501\"}"
                            )
                    )
            ),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "401", description = "Não autorizado - verifique as credenciais")
    })
    @PostMapping
    public ResponseEntity<CardResponse> criar(
            @Parameter(
                    description = "Dados do cartão a ser criado", 
                    required = true,
                    schema = @Schema(implementation = CreateCardRequest.class)
            )
            @Valid @RequestBody CreateCardRequest request) {
        boolean cartaoJaExiste = cardService.buscarPorNumero(request.numeroCartao()).isPresent();
        Card cartao = cardService.criarCartao(request.numeroCartao(), request.senha());
        CardResponse response = new CardResponse(cartao.getSenha(), cartao.getNumeroCartao());
        return new ResponseEntity<>(response, cartaoJaExiste ? HttpStatus.UNPROCESSABLE_ENTITY : HttpStatus.CREATED);
    }

    /**
     * Consulta o saldo de um cartão pelo seu número
     * Retorna 200 (OK) com o saldo se o cartão existe
     * Retorna 404 (Not Found) se o cartão não existe
     */
    @Operation(
            summary = "Consultar saldo do cartão",
            description = "Consulta o saldo atual de um cartão pelo seu número. Retorna o saldo com duas casas decimais."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200", 
                    description = "Saldo consultado com sucesso",
                    content = @Content(
                            mediaType = "text/plain",
                            examples = @ExampleObject(value = "500.00")
                    )
            ),
            @ApiResponse(responseCode = "404", description = "Cartão não encontrado"),
            @ApiResponse(responseCode = "401", description = "Não autorizado - verifique as credenciais")
    })
    @GetMapping("/{numeroCartao}")
    public ResponseEntity<String> obterSaldo(
            @Parameter(
                    description = "Número do cartão", 
                    required = true,
                    example = "6549873025634501"
            )
            @PathVariable String numeroCartao) {
        Optional<Card> cartao = cardService.buscarPorNumero(numeroCartao);
        return cartao
                .map(c -> ResponseEntity.ok(c.getSaldo().setScale(2, RoundingMode.HALF_EVEN).toString()))
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }
}


