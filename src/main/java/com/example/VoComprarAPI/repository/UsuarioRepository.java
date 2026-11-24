package com.example.VoComprarAPI.repository;

import com.example.VoComprarAPI.model.Mercado;
import com.example.VoComprarAPI.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UsuarioRepository extends JpaRepository <Usuario, Integer>{
    List<Usuario> findByNomeContainingIgnoreCase(String nome);
    boolean existsByNomeIgnoreCase(String nome);
}
