package com.example.VoComprarAPI.repository;

import com.example.VoComprarAPI.model.ItemLista;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ItemListaRepository extends JpaRepository <ItemLista ,Integer> {
    //TODOS OS ITENS DA LISTA
    List <ItemLista> findByListaId (Integer listaId);


    //TAL PRODUTO NA LISTA
    Optional <ItemLista> findByListaIdAndProdutoId(Integer listaId, Integer produtoId);

//    List <ItemLista> findByNomeProdutoContainingIgnoreCase(String nomeProduto);

    List<ItemLista> findByListaIdAndProdutoNomeContainingIgnoreCase(Integer listaId, String nome);
}
