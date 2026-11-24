package com.example.VoComprarAPI.controller;

import com.example.VoComprarAPI.model.Usuario;
import com.example.VoComprarAPI.service.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping("/criar")
    @ResponseStatus(HttpStatus.CREATED)
    public Usuario criarUsuario(@RequestBody Usuario usuario){
        return usuarioService.criar(usuario);
    }

    @GetMapping ("/listar")
    public List <Usuario> todosUsuarios(){
        return usuarioService.listar();
    }

    @GetMapping("/buscar")
    public List <Usuario> buscarPorNome (@RequestParam String nome){
        return usuarioService.buscarPorNome(nome);
    }

    @GetMapping("/{id}")
    public Usuario buscarPeloId(@PathVariable Integer id){
        return usuarioService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Usuario atualizar (@PathVariable Integer id, @RequestBody Usuario att){
        return usuarioService.atualizar(id, att);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar (@PathVariable Integer id){
        usuarioService.deletar(id);
    }


}
