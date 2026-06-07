package com.example.demo.controller;

import com.example.demo.entity.RespostaChamado;
import com.example.demo.repository.RespostaChamadoRepository;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/respostas")
public class RespostaChamadoController {

    @Autowired
    private RespostaChamadoRepository repository;

    @GetMapping
    public List<RespostaChamado> listar() {
        return repository.findAll();
    }

    @PostMapping
    public RespostaChamado salvar(
            @RequestBody RespostaChamado resposta) {

        resposta.setData(LocalDateTime.now());

        return repository.save(resposta);
    }
}