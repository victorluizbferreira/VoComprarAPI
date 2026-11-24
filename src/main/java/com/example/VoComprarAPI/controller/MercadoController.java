package com.example.VoComprarAPI.controller;


import com.example.VoComprarAPI.model.Mercado;
import com.example.VoComprarAPI.service.MercadoService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/mercados")
public class MercadoController {
    private final MercadoService mercadoService;

    public MercadoController(MercadoService mercadoService) {
        this.mercadoService = mercadoService;
    }

    @PostMapping("/criar")
    @ResponseStatus(HttpStatus.CREATED)
    public Mercado criarMercado (@RequestBody Mercado mercado){
        return mercadoService.criar(mercado);
    }

    @GetMapping("/listar")
    public List <Mercado> todosMercados (){
        return mercadoService.listar();
    }

    @GetMapping("/buscar")
    public List <Mercado> buscarPorNome(@RequestParam String nome){
        return mercadoService.buscarPorNome(nome);
    }

    @GetMapping ("/{id}")
    public Mercado buscarPeloId (@PathVariable Integer id){
        return  mercadoService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Mercado atualizar (@PathVariable Integer id, @RequestBody Mercado att){
        return mercadoService.atualizar(id, att);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar (@PathVariable Integer id){
        mercadoService.deletar(id);
    }
}
