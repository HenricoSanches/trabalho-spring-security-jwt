package com.example.demo.controller;

import com.example.demo.entity.Chamado;
import com.example.demo.enums.StatusChamado;
import com.example.demo.repository.ChamadoRepository;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/chamados")
public class ChamadoController {

    @Autowired
    private ChamadoRepository repository;

    @GetMapping
    public List<Chamado> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Chamado buscar(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    @PostMapping
    public Chamado criar(@RequestBody Chamado chamado) {

        chamado.setStatus(StatusChamado.ABERTO);
        chamado.setDataAbertura(LocalDateTime.now());
        chamado.setDataAtualizacao(LocalDateTime.now());

        return repository.save(chamado);
    }

    @PatchMapping("/{id}/status")
    public Chamado alterarStatus(
            @PathVariable Long id,
            @RequestParam StatusChamado status) {

        Chamado chamado =
                repository.findById(id).orElseThrow();

        chamado.setStatus(status);
        chamado.setDataAtualizacao(LocalDateTime.now());

        return repository.save(chamado);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}