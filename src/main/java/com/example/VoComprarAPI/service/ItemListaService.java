package com.example.VoComprarAPI.service;

import com.example.VoComprarAPI.model.ItemLista;
import com.example.VoComprarAPI.model.Lista;
import com.example.VoComprarAPI.model.Produto;
import com.example.VoComprarAPI.repository.ItemListaRepository;
import com.example.VoComprarAPI.repository.ListaRepository;
import com.example.VoComprarAPI.repository.ProdutoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ItemListaService  {
    private final ItemListaRepository itemListaRepository;
    private final ListaRepository listaRepository;
    private final ProdutoRepository produtoRepository;

    public ItemListaService(ItemListaRepository itemListaRepository, ListaRepository listaRepository, ProdutoRepository produtoRepository) {
        this.itemListaRepository = itemListaRepository;
        this.listaRepository = listaRepository;
        this.produtoRepository = produtoRepository;
    }

    private void validar (Integer qtd){
        if(qtd ==null || qtd <=0){
            throw  new ResponseStatusException(HttpStatus.BAD_REQUEST, "A quatiddade minima de itens no carrinho é 1");
        }
    }

    public List <ItemLista> buscarPorNome(Integer listaId , String nomeProduto){
        if (nomeProduto == null || nomeProduto.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Informe um nome para a busca");
        }
        return itemListaRepository.findByListaIdAndProdutoNomeContainingIgnoreCase(listaId, nomeProduto.trim());
    }

    public ItemLista buscarItemDaLista(Integer listaId, Integer produtoId){
        return itemListaRepository.findByListaIdAndProdutoId(listaId, produtoId).orElseThrow(()
                -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto não encontrado na lista"));
    }

    public List<ItemLista> listar(Integer listaId){
        if(!listaRepository.existsById(listaId)){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Lista não encontrada ");
        }
        return itemListaRepository.findByListaId(listaId);
    }

    //ADICIONA UM PRODUTO NA LISTA E SE CASO ESSE PRODUTO JA ESTIVER NA LISTA SOMA A QUANTIDADE DELE
    @Transactional
    public ItemLista adicionarALista(Integer qtd, Integer listaId, Integer produtoId){
        if (produtoId == null){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Id do produto é obrigatorio");
        }
        validar(qtd);

        Lista lista = listaRepository.findById(listaId).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Lista não encontrada"));
        Produto produto = produtoRepository.findById(produtoId).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto não encotrado"));
        ItemLista item = itemListaRepository.findByListaIdAndProdutoId(listaId, produtoId).orElse(null);
        if(item != null){
            item.setQtdItem(item.getQtdItem() + qtd);
        }else {
            item = new ItemLista(qtd, lista, produto);
        }
        return itemListaRepository.save(item);
    }


    @Transactional
    public ItemLista atualizarQtd(Integer listaId, Integer produtoId, Integer qtd){
        validar(qtd);
        ItemLista item = buscarItemDaLista(listaId, produtoId);
        item.setQtdItem(qtd);
        return itemListaRepository.save(item);
    }

    @Transactional
    public void deletar (Integer listaId, Integer produtoId){
        itemListaRepository.delete(buscarItemDaLista(listaId, produtoId));
    }
}
