package com.example.VoComprarAPI.repository;

import com.example.VoComprarAPI.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository <Usuario, Integer>{
}
