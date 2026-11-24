package com.example.VoComprarAPI.repository;

import com.example.VoComprarAPI.model.Mercado;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MercadoRepository extends JpaRepository <Mercado, Integer>{
    List<Mercado> findByNomeContainingIgnoreCase(String nome);

    boolean existsByNomeIgnoreCaseAndEnderecoIgnoreCase(String nome, String endereco);
}


