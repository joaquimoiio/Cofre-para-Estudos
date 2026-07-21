package com.cofre.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "movimentacao")
public class Movimentacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long cofreId;
    @Enumerated(EnumType.STRING)
    private TipoMovimentacao tipo;
    private BigDecimal valor;
    private LocalDateTime dataMovimentacao;

    public Movimentacao() {}

    public Movimentacao(Long cofreId, TipoMovimentacao tipo, BigDecimal valor, LocalDateTime dataMovimentacao) {
        this.cofreId = cofreId;
        this.tipo = tipo;
        this.valor = valor;
        this.dataMovimentacao = dataMovimentacao;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCofreId() {
        return cofreId;
    }

    public void setCofreId(Long cofreId) {
        this.cofreId = cofreId;
    }

    public TipoMovimentacao getTipo() {
        return tipo;
    }

    public void setTipo(TipoMovimentacao tipo) {
        this.tipo = tipo;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public LocalDateTime getDataMovimentacao() {
        return dataMovimentacao;
    }

    public void setDataMovimentacao(LocalDateTime dataMovimentacao) {
        this.dataMovimentacao = dataMovimentacao;
    }
}
