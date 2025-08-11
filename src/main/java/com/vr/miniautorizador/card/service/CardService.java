package com.vr.miniautorizador.card.service;

import java.math.BigDecimal;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.vr.miniautorizador.card.domain.Card;
import com.vr.miniautorizador.card.repository.CardRepository;

/**
 * Serviço responsável por gerenciar os cartões
 * Contém as regras de negócio para criação, consulta e atualização de cartões
 */
@Service
public class CardService {

    // Saldo inicial de todo cartão criado: R$ 500,00
    public static final BigDecimal SALDO_INICIAL = new BigDecimal("500.00");

    private final CardRepository cardRepository;

    public CardService(CardRepository cardRepository) {
        this.cardRepository = cardRepository;
    }

    /**
     * Cria um novo cartão com saldo inicial de R$ 500,00
     * Se o cartão já existe, retorna o cartão existente
     */
    @Transactional
    public Card criarCartao(String numeroCartao, String senha) {
        if (cardRepository.existsById(numeroCartao)) {
            return cardRepository.findById(numeroCartao).orElseThrow();
        }
        Card cartao = new Card(numeroCartao, senha, SALDO_INICIAL);
        return cardRepository.save(cartao);
    }

    /**
     * Busca um cartão pelo seu número
     * Retorna Optional vazio se o cartão não existe
     */
    @Transactional(readOnly = true)
    public Optional<Card> buscarPorNumero(String numeroCartao) {
        return cardRepository.findById(numeroCartao);
    }

    /**
     * Debita um valor do saldo do cartão
     * O cartão deve existir, senão lança exception
     */
    @Transactional
    public void debitar(String numeroCartao, BigDecimal valor) {
        Card cartao = cardRepository.findById(numeroCartao).orElseThrow();
        cartao.debitarSaldo(valor);
        cardRepository.save(cartao);
    }
}


