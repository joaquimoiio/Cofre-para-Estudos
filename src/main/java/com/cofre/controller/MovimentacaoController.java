package com.cofre.controller;

import com.cofre.dto.MovimentacaoRequest;
import com.cofre.dto.MovimentacaoResponse;
import com.cofre.service.MovimentacaoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movimentacoes")
public class MovimentacaoController {

    private final MovimentacaoService movimentacaoService;

    public MovimentacaoController(MovimentacaoService movimentacaoService) {
        this.movimentacaoService = movimentacaoService;
    }

    @PostMapping("/{cofreId}")
    public ResponseEntity<MovimentacaoResponse> movimentar(@PathVariable Long cofreId, @RequestBody MovimentacaoRequest request) {
        MovimentacaoResponse response = movimentacaoService.movimentar(cofreId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/cofre/{cofreId}")
    public ResponseEntity<List<MovimentacaoResponse>> buscarPorCofre(@PathVariable Long cofreId) {
        return ResponseEntity.ok(movimentacaoService.buscarPorCofre(cofreId));
    }
}
