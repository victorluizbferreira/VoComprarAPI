package com.example.VoComprarAPI.repository;

import com.example.VoComprarAPI.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProdutoRepository extends JpaRepository <Produto, Integer>{
    List <Produto> findByNomeContainingIgnoreCase(String nome);
    List<Produto> findByCategoria (String categoria);
}
