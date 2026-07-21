package com.cofre.service;

import com.cofre.dto.CofreRequest;
import com.cofre.dto.CofreResponse;
import com.cofre.model.Cofre;
import com.cofre.repository.CofreRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CofreService {

    private final CofreRepository cofreRepository;

    public CofreService(CofreRepository repository){
        this.cofreRepository = repository;
    }

    public CofreResponse salvar(CofreRequest request){
      Cofre cofre = new Cofre(request.getNome(), request.getValorAtual(), request.getDataCriacao());
      Cofre salvarCofre = cofreRepository.save(cofre);
      return toResponse(salvarCofre);
    }

    public CofreResponse buscarCofrePorId(Long id) {
        Cofre cofre = buscarEntidade(id);
        return toResponse(cofre);
    }

    public List<CofreResponse> buscarTodosCofres(){
        return cofreRepository.findAll().stream().map(this::toResponse).toList();
    }

    public void deletarCofre(Long id){
        Cofre cofre = buscarEntidade(id);
        cofreRepository.delete(cofre);
    }

    public CofreResponse atualizarCofre(Long id, CofreRequest request){
        Cofre cofre = buscarEntidade(id);
        cofre.setNome(request.getNome());
        Cofre cofreAtualizado = cofreRepository.save(cofre);
        return toResponse(cofreAtualizado);
    }

    private Cofre buscarEntidade(Long id) {
        return cofreRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cofre não encontrado: " + id));
    }

    private CofreResponse toResponse(Cofre cofre){
        return new CofreResponse(cofre.getId(), cofre.getNome(), cofre.getValorAtual());
    }
}
