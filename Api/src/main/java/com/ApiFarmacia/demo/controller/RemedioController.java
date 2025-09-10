package com.ApiFarmacia.demo.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ApiFarmacia.demo.model.Remedio;
import com.ApiFarmacia.demo.service.RemedioService;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/remedios")
public class RemedioController {

    private final RemedioService remedioService;

    public RemedioController(RemedioService remedioService) {
        this.remedioService = remedioService;
    }

    @GetMapping("/listar")
    public List<Remedio> listarRemedios() {
        return remedioService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Remedio> buscarPorId(@PathVariable Long id) {
        return remedioService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping // criar novo remédio
    public ResponseEntity<Remedio> salvar(@Validated @RequestBody Remedio remedio) {
        return ResponseEntity.ok(remedioService.salvar(remedio));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Remedio> atualizar(@PathVariable Long id, @RequestBody Remedio remedio) {
        try {
            return ResponseEntity.ok(remedioService.atualizar(id, remedio));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        remedioService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
