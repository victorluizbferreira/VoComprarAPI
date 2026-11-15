package com.example.VoComprarAPI.controller;


import com.example.VoComprarAPI.model.Produto;
import com.example.VoComprarAPI.service.ProdutoService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProdutoController {
    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @PostMapping("/produtos/criar")
    @ResponseStatus (HttpStatus.CREATED)
    public Produto adicionarProduto(@RequestBody Produto produto){
        return produtoService.adicionar(produto);
    }

    @GetMapping ("/produtos")
    public List <Produto> todosProdutos(){
        return produtoService.listar();
    }

    @GetMapping ("/produto/buscarNome")
    public List <Produto> buscarPorNome(@RequestParam String nome){
        return produtoService.buscarPorNome(nome);
    }

    @GetMapping ("/produtos/{id}")
    public Produto buscarPeloId (@PathVariable Integer id){
        return produtoService.buscarPorId(id);
    }

    @GetMapping ("/produtos/buscaCategoria")
    public  List <Produto> buscaPelaCategoria(@RequestParam String categoria){
        return produtoService.buscarPorCategoria(categoria);
    }

    @PutMapping("/produto/atualizar/{id}")
    public Produto atualizar (@PathVariable Integer id, @RequestBody Produto att){
        return  produtoService.atualizar(id, att);
    }

    @DeleteMapping("/produto/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar (@PathVariable Integer id){
        produtoService.deletar(id);

    }
}
