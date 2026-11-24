package com.example.VoComprarAPI.controller;


import com.example.VoComprarAPI.model.Produto;
import com.example.VoComprarAPI.service.ProdutoService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {
        private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @PostMapping("/criar")
    @ResponseStatus (HttpStatus.CREATED)
    public Produto adicionarProduto(@RequestBody Produto produto){
        return produtoService.criar(produto);
    }

    @GetMapping ("/listar")
    public List <Produto> todosProdutos(){
        return produtoService.listar();
    }

    @GetMapping ("/buscar")
    public List <Produto> buscarPorNome(@RequestParam String nome){
        return produtoService.buscarPorNome(nome);
    }

    @GetMapping ("/{id}")
    public Produto buscarPeloId (@PathVariable Integer id){
        return produtoService.buscarPorId(id);
    }

    @GetMapping ("/categoria")
    public  List <Produto> buscaPelaCategoria(@RequestParam String categoria){
        return produtoService.buscarPorCategoria(categoria);
    }

    @PutMapping("/{id}")
    public Produto atualizar (@PathVariable Integer id, @RequestBody Produto att){
        return  produtoService.atualizar(id, att);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar (@PathVariable Integer id){
        produtoService.deletar(id);

    }
}
