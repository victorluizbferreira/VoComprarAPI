package com.example.VoComprarAPI.repository;

import com.example.VoComprarAPI.model.Lista;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ListaRepository extends JpaRepository <Lista, Integer > {
    List<Lista> findByUsuarioId(Integer usuarioId);
}
