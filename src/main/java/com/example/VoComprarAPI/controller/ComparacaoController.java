package com.example.VoComprarAPI.controller;

import com.example.VoComprarAPI.dto.MercadoComparacao;
import com.example.VoComprarAPI.dto.MercadoComparacao;
import com.example.VoComprarAPI.service.ComparacaoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/listas/{listaId}/comparacao")
public class ComparacaoController {
    private final ComparacaoService comparacaoService;

    public ComparacaoController(ComparacaoService comparacaoService) {
        this.comparacaoService = comparacaoService;
    }

    @GetMapping
    public List<MercadoComparacao> compararTodos(@PathVariable Integer listaId) {
        return comparacaoService.compararTodos(listaId);
    }

    @GetMapping("/{mercadoId}")
    public MercadoComparacao compararUm(@PathVariable Integer listaId,
                                        @PathVariable Integer mercadoId) {
        return comparacaoService.compararUm(listaId, mercadoId);
    }
}