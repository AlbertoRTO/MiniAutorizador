package com.vr.miniautorizador.card.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

/**
 * Representa um cartão no sistema
 * Cada cartão tem um número, senha e saldo
 * O saldo inicial de todo cartão é R$ 500,00
 */
@Entity
@Table(name = "cartoes")
public class Card {

    @Id
    @Column(name = "numero_cartao", length = 19, nullable = false, unique = true)
    private String numeroCartao;

    @NotBlank
    @Size(min = 4, max = 255)
    @Column(name = "senha", nullable = false)
    private String senha;

    @Column(name = "saldo", nullable = false, precision = 15, scale = 2)
    private BigDecimal saldo;

    // Construtor vazio obrigatório para o JPA
    protected Card() { }

    // Construtor para criar um novo cartão
    public Card(String numeroCartao, String senha, BigDecimal saldo) {
        this.numeroCartao = numeroCartao;
        this.senha = senha;
        this.saldo = saldo;
    }

    // Retorna o número do cartão
    public String getNumeroCartao() {
        return numeroCartao;
    }

    // Retorna a senha do cartão
    public String getSenha() {
        return senha;
    }

    // Retorna o saldo atual do cartão
    public BigDecimal getSaldo() {
        return saldo;
    }

    // Atualiza o saldo do cartão
    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }
    
    // Verifica se a senha informada está correta
    public boolean senhaCorreta(String senhaInformada) {
        return this.senha.equals(senhaInformada);
    }
    
    // Verifica se o cartão tem saldo suficiente para o valor
    public boolean temSaldoSuficiente(BigDecimal valor) {
        return this.saldo.compareTo(valor) >= 0;
    }
    
    // Debita um valor do saldo do cartão
    public void debitarSaldo(BigDecimal valor) {
        this.saldo = this.saldo.subtract(valor);
    }
}


