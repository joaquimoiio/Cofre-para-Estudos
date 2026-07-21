package com.cofre.dto;

import java.math.BigDecimal;

public class CofreResponse {
    private Long id;
    private String nome;
    private BigDecimal valorAtual;

    public CofreResponse(Long id, String nome, BigDecimal valorAtual) {
        this.id = id;
        this.nome = nome;
        this.valorAtual = valorAtual;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public BigDecimal getValorAtual() {
        return valorAtual;
    }
}
