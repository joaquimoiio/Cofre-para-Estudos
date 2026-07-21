package com.cofre.service;

import com.cofre.dto.MovimentacaoRequest;
import com.cofre.dto.MovimentacaoResponse;
import com.cofre.model.Cofre;
import com.cofre.model.Movimentacao;
import com.cofre.model.TipoMovimentacao;
import com.cofre.repository.CofreRepository;
import com.cofre.repository.MovimentacaoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class MovimentacaoService {

    private final MovimentacaoRepository movimentacaoRepository;
    private final CofreRepository cofreRepository;

    public MovimentacaoService(MovimentacaoRepository movimentacaoRepository, CofreRepository cofreRepository) {
        this.movimentacaoRepository = movimentacaoRepository;
        this.cofreRepository = cofreRepository;
    }

    @Transactional
    public MovimentacaoResponse movimentar(Long cofreId, MovimentacaoRequest request) {
        Cofre cofre = cofreRepository.findById(cofreId)
                .orElseThrow(() -> new RuntimeException("Cofre não encontrado: " + cofreId));
        BigDecimal valor = request.getValor();
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("O valor da movimentação deve ser positivo.");
        }
        BigDecimal saldoAtual = cofre.getValorAtual() == null ? BigDecimal.ZERO : cofre.getValorAtual();

        if (request.getTipo() == TipoMovimentacao.DEPOSITO) {
            saldoAtual = saldoAtual.add(valor);
        } else if (request.getTipo() == TipoMovimentacao.RETIRADA) {
            if (saldoAtual.compareTo(valor) < 0) {
                throw new RuntimeException("Saldo insuficiente para a retirada. Saldo atual: " + saldoAtual);
            }
            saldoAtual = saldoAtual.subtract(valor);
        } else {
            throw new RuntimeException("Tipo de movimentação inválido.");
        }
        cofre.setValorAtual(saldoAtual);
        cofreRepository.save(cofre);
        Movimentacao movimentacao = new Movimentacao(
                cofre.getId(),
                request.getTipo(),
                valor,
                LocalDateTime.now()
        );
        Movimentacao salva = movimentacaoRepository.save(movimentacao);

        return toResponse(salva, saldoAtual);
    }

    public List<MovimentacaoResponse> buscarPorCofre(Long cofreId) {
        return movimentacaoRepository.findByCofreId(cofreId).stream()
                .map(mov -> toResponse(mov, null))
                .toList();
    }

    private MovimentacaoResponse toResponse(Movimentacao movimentacao, BigDecimal saldoAtual) {
        return new MovimentacaoResponse(
                movimentacao.getId(),
                movimentacao.getCofreId(),
                movimentacao.getTipo(),
                movimentacao.getValor(),
                movimentacao.getDataMovimentacao(),
                saldoAtual
        );
    }
}
