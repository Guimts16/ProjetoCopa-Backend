package com.fatec.services;

import com.fatec.entities.Jogador;
import com.fatec.repository.JogadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class JogadorService {

    @Autowired
    private JogadorRepository repository;

    public List<Jogador> listarTodos() {
        return repository.findAll();
    }

    public Optional<Jogador> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Jogador criar(Jogador jogador) {
        return repository.save(jogador);
    }

    public Jogador atualizar(Long id, Jogador jogadorAtualizado) {
        return repository.findById(id).map(jogador -> {
            jogador.setNome(jogadorAtualizado.getNome());
            jogador.setSelecao(jogadorAtualizado.getSelecao());
            jogador.setPosicao(jogadorAtualizado.getPosicao());
            jogador.setObtida(jogadorAtualizado.getObtida());
            return repository.save(jogador);
        }).orElseThrow(() -> new RuntimeException("Jogador não encontrado com ID: " + id));
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}
