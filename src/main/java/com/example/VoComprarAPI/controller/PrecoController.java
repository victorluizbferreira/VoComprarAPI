package com.example.VoComprarAPI.controller;


import com.example.VoComprarAPI.dto.PrecoRequest;
import com.example.VoComprarAPI.model.Preco;
import com.example.VoComprarAPI.service.PrecoService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/precos")
public class PrecoController {
    private final PrecoService precoService;

    public PrecoController(PrecoService precoService) {
        this.precoService = precoService;
    }

    //CRAIR UM PRECO PRA PRODUTO OU ATUALIZAR O PRECO TBM
    @PostMapping ("/criar")
    @ResponseStatus(HttpStatus.CREATED)
    public Preco salvarPreco(@RequestBody PrecoRequest request){
            return precoService.salvar(request);
    }


    //TESTAR DPS, DEU ERRO DE "No static resource mercados/produto/65."
    @GetMapping("/produto/{produtoId}")
    public List <Preco> listaPrecosDeProduto(@PathVariable Integer produtoId){
        return precoService.listaPorProduto(produtoId);
    }

    //TESTAR DPS
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Integer id){
        precoService.deletar(id);
    }


}
