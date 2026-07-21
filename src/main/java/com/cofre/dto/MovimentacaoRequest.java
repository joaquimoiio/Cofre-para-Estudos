package com.cofre.dto;

import com.cofre.model.TipoMovimentacao;

import java.math.BigDecimal;

public class MovimentacaoRequest {
    private TipoMovimentacao tipo;
    private BigDecimal valor;

    public MovimentacaoRequest() {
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
}
