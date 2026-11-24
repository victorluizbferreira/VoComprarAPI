package com.example.VoComprarAPI.service;

import com.example.VoComprarAPI.dto.ListaRequest;
import com.example.VoComprarAPI.model.Lista;
import com.example.VoComprarAPI.model.Usuario;
import com.example.VoComprarAPI.repository.ItemListaRepository;
import com.example.VoComprarAPI.repository.ListaRepository;
import com.example.VoComprarAPI.repository.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ListaService {
    private final ListaRepository listaRepository;
    private final ItemListaRepository itemListaRepository;
    private final UsuarioService usuarioService ;

    public ListaService(ListaRepository listaRepository, ItemListaRepository itemListaRepository, UsuarioRepository usuarioRepository, UsuarioService usuarioService) {
        this.listaRepository = listaRepository;
        this.itemListaRepository = itemListaRepository;
        this.usuarioService = usuarioService;

    }

    private void validar(String nome) {
        if (nome == null || nome.isBlank()) {
          throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Nome da lista é obrigatório");
       }
    }

    @Transactional
    public Lista criar (ListaRequest request){
        if(request.getUsuarioId() == null){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "É obrigatorio informar o id do usuario");
        }
        validar(request.getNome());
        Usuario usuario = usuarioService.buscarPorId(request.getUsuarioId());
        Lista lista = new Lista();
        lista.setNome(request.getNome().trim());
        lista.setUsuario(usuario);
        return listaRepository.save(lista);
    }

    public List<Lista> listarPorUsuario(Integer id) {
        usuarioService.buscarPorId(id);
        return listaRepository.findByUsuarioId(id);
    }

    public Lista buscarPorId(Integer id) {
        return listaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Lista não encontrada"));
    }

    @Transactional
    public Lista atualizar (Integer id, ListaRequest att){
        validar(att.getNome());
        Lista lista = buscarPorId(id);
        lista.setNome(att.getNome().trim());
        return listaRepository.save(lista);
    }

    @Transactional
    public void deletar(Integer id){
        buscarPorId(id);
        //APAGA OS ITENS ANTES DE APAGAR A LISTA
        itemListaRepository.deleteAll(itemListaRepository.findByListaId(id));
        listaRepository.deleteById(id);
    }
}
