package com.cofre.dto;

import com.cofre.model.TipoMovimentacao;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class MovimentacaoResponse {
    private Long id;
    private Long cofreId;
    private TipoMovimentacao tipo;
    private BigDecimal valor;
    private LocalDateTime dataMovimentacao;
    private BigDecimal saldoAtual;

    public MovimentacaoResponse(Long id, Long cofreId, TipoMovimentacao tipo, BigDecimal valor,
                                LocalDateTime dataMovimentacao, BigDecimal saldoAtual) {
        this.id = id;
        this.cofreId = cofreId;
        this.tipo = tipo;
        this.valor = valor;
        this.dataMovimentacao = dataMovimentacao;
        this.saldoAtual = saldoAtual;
    }

    public Long getId() {
        return id;
    }

    public Long getCofreId() {
        return cofreId;
    }

    public TipoMovimentacao getTipo() {
        return tipo;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public LocalDateTime getDataMovimentacao() {
        return dataMovimentacao;
    }

    public BigDecimal getSaldoAtual() {
        return saldoAtual;
    }
}
