package com.example.demo_datidb.controller;

import org.springframework.web.bind.annotation.*;
import com.example.demo_datidb.repository.MessaggioRepository;
import com.example.demo_datidb.entity.Messaggio;

@RestController
@RequestMapping("/v3")
public class CiaoController {

    private final MessaggioRepository repository;

    public CiaoController(MessaggioRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/ciao")
    public String ciao() {
        Messaggio messaggio = repository.findAll()
                .stream()
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Nessun dato trovato"));

        return messaggio.getTesto();
    }
}