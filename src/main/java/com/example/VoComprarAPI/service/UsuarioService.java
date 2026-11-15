package com.example.VoComprarAPI.service;

import com.example.VoComprarAPI.model.Usuario;
import com.example.VoComprarAPI.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario criar (Usuario usuario){
        return usuarioRepository.save(usuario);
    }

    public List <Usuario> listar(){
        return usuarioRepository.findAll();
    }

    public Usuario buscarPorId (Integer id){
        return usuarioRepository.findById(id).orElseThrow(()-> new RuntimeException("Usuario não emconrtrado"));
    }


    public Usuario atualizar(Integer id, Usuario att){
        Usuario existe = buscarPorId(id);
        existe.setNome(att.getNome());
        return usuarioRepository.save(existe);
    }

    public void deletar (Integer id){
        usuarioRepository.deleteById(id);
    }


}
