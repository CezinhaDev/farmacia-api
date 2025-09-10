package com.ApiFarmacia.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.ApiFarmacia.demo.model.Remedio;
import com.ApiFarmacia.demo.repository.RemedioRepository;

@Service
public class RemedioService {

    private final RemedioRepository remedioRepository;

    public RemedioService(RemedioRepository remedioRepository) {
        this.remedioRepository = remedioRepository;
    }

    // Listar todos os remédios
    public List<Remedio> listarTodos() {
        return remedioRepository.findAll();
        
    }

    // Buscar remédio por ID
    public Optional<Remedio> buscarPorId(Long id) {
        return remedioRepository.findById(id);
    }

    // Salvar um novo remédio
    public Remedio salvar(Remedio remedio) {
        return remedioRepository.save(remedio);
    }

    // Atualizar remédio existente
    public Remedio atualizar(Long id, Remedio remedioAtualizado) {
        Remedio remedio = remedioRepository.findById(id)
                .orElseThrow();

        remedio.setNome(remedioAtualizado.getNome());
        remedio.setDescricao(remedioAtualizado.getDescricao());
        remedio.setPreco(remedioAtualizado.getPreco());
        remedio.setQuantidade(remedioAtualizado.getQuantidade());
        remedio.setFabricante(remedioAtualizado.getFabricante());
        remedio.setValidade(remedioAtualizado.getValidade());

        return remedioRepository.save(remedio);
    }

    // Deletar remédio por ID
    public void deletar(Long id) {
        if(!remedioRepository.existsById(id)) {
            throw new RuntimeException("Remédio não encontrado com ID: " + id);
        }
        remedioRepository.deleteById(id);
    }
}
