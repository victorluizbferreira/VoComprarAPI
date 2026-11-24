package com.example.VoComprarAPI.controller;



import com.example.VoComprarAPI.dto.ItemListaRequest;
import com.example.VoComprarAPI.model.ItemLista;
import com.example.VoComprarAPI.service.ItemListaService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/listas/{listaId}/itens")
public class ItemListaController {
    private final ItemListaService itemListaService;

    public ItemListaController(ItemListaService itemListaService) {
        this.itemListaService = itemListaService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ItemLista adicionarItem(@PathVariable Integer listaId, @RequestBody ItemListaRequest request){
        return itemListaService.adicionarALista(request.getQuantidade(), listaId, request.getProdutoId());
    }

    @GetMapping
    public List <ItemLista> todosItens(@PathVariable Integer listaId){
        return itemListaService.listar(listaId);

    }

    //TA MEIO FUDIDO ISSO VER DPS
//    @GetMapping ("/buscar{listaId}")
//    public List <ItemLista> buscarPorNome(@RequestParam String nomeProduto, @PathVariable Integer listaId){
//        return itemListaService.buscarPorNome(nomeProduto);
//
//    }

    @GetMapping("/{produtoId}")
    public ItemLista buscarItemNaListaPorId(@PathVariable Integer listaId, @PathVariable Integer produtoId){
        return itemListaService.buscarItemDaLista(listaId, produtoId);
    }

    @PutMapping("/{produtoId}")
    public ItemLista atualizarQtd (@PathVariable Integer listaId,
                                   @PathVariable Integer produtoId,
                                   @RequestBody ItemListaRequest request){
        return itemListaService.atualizarQtd(listaId, produtoId, request.getQuantidade());
    }

    @DeleteMapping("/{produtoId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Integer listaId, @PathVariable Integer produtoId){
        itemListaService.deletar(listaId, produtoId);

    }
}