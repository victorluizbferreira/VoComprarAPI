package com.example.VoComprarAPI.controller;

import com.example.VoComprarAPI.dto.ListaRequest;
import com.example.VoComprarAPI.model.Lista;
import com.example.VoComprarAPI.service.ListaService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/listas")
public class ListaController {
    private final ListaService listaService;

    public ListaController(ListaService listaService) {
        this.listaService = listaService;

    }

    @PostMapping("/criar")
    @ResponseStatus (HttpStatus.CREATED)
    public Lista criar(@RequestBody ListaRequest request){
        return listaService.criar(request);
    }

    @GetMapping("/listar")
    public List <Lista> todasListas(@RequestParam Integer usuarioId){
        return listaService.listarPorUsuario(usuarioId);
    }

    @GetMapping("/{id}")
    public Lista buscarPeloId(@PathVariable Integer id){
        return listaService.buscarPorId(id);
    }


    //OU ACERTEI NA CAGADA OU ERA PRA SER PUT
    @PutMapping("/{id}")
    public Lista atualizar (@PathVariable Integer id, @RequestBody ListaRequest att){
        return listaService.atualizar(id, att);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar (@PathVariable Integer id){
        listaService.deletar(id);
    }
}



