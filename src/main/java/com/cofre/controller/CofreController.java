package com.cofre.controller;

import com.cofre.dto.CofreRequest;
import com.cofre.dto.CofreResponse;
import com.cofre.service.CofreService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cofres")
public class CofreController {

    private final CofreService cofreService;

    public CofreController(CofreService cofreService) {
        this.cofreService = cofreService;
    }

    @PostMapping
    public ResponseEntity<CofreResponse> salvar(@RequestBody CofreRequest request) {
        CofreResponse response = cofreService.salvar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<CofreResponse>> buscarTodos() {
        return ResponseEntity.ok(cofreService.buscarTodosCofres());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CofreResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(cofreService.buscarCofrePorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CofreResponse> atualizar(@PathVariable Long id, @RequestBody CofreRequest request) {
        return ResponseEntity.ok(cofreService.atualizarCofre(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        cofreService.deletarCofre(id);
        return ResponseEntity.noContent().build();
    }
}
