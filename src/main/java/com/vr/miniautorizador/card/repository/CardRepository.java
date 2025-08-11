package com.vr.miniautorizador.card.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vr.miniautorizador.card.domain.Card;

/**
 * Repositório para acessar dados dos cartões no banco de dados
 * Herda métodos básicos do JpaRepository como save, findById, etc.
 */
public interface CardRepository extends JpaRepository<Card, String> {
}


