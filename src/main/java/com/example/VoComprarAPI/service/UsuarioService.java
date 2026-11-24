package com.example.VoComprarAPI.service;

import com.example.VoComprarAPI.model.Usuario;
import com.example.VoComprarAPI.repository.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    private void validar(Usuario usuario){
        if (usuario == null || vazio(usuario.getNome())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Nome é obrigatórios");
        }
    }

    private boolean vazio(String texto) {
        return texto == null || texto.isBlank();
    }

    @Transactional
    public Usuario criar (Usuario usuario){
        validar(usuario);
        if(usuarioRepository.existsByNomeIgnoreCase(usuario.getNome().trim())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Usuaraio  já cadastrado");
        }
        return usuarioRepository.save(usuario);
    }

    public List <Usuario> listar(){
        return usuarioRepository.findAll();
    }

    public Usuario buscarPorId (Integer id){
        return usuarioRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,  "Usuario não emconrtrado"));
    }

    public List <Usuario> buscarPorNome (String nome){
        if(nome == null || nome.isBlank()){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Informe o nome de usuario");
        }
        return usuarioRepository.findByNomeContainingIgnoreCase(nome.trim());
    }

    @Transactional
    public Usuario atualizar(Integer id, Usuario att){
        validar(att);
        Usuario existe = buscarPorId(id);
        existe.setNome(att.getNome().trim());
        return usuarioRepository.save(existe);
    }

    @Transactional
    public void deletar (Integer id){
        buscarPorId(id);
        usuarioRepository.deleteById(id);
    }


}
