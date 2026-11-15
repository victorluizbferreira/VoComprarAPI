package com.example.VoComprarAPI.repository;

import com.example.VoComprarAPI.model.Preco;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PrecoRepository extends JpaRepository <Preco, Integer>{

    //TODOS OS PRECOS DE UM PRODUTO SO
    List<Preco> findByProdutoId (Integer produtoId);

    //PRECO DO PRODUTO NUM MERCADO
    Optional<Preco> findByProdutoIdAndMercadoId(Integer produtoId, Integer mercadoId);
}
