package com.example.VoComprarAPI.service;

import com.example.VoComprarAPI.model.Mercado;
import com.example.VoComprarAPI.repository.MercadoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class MercadoService {
    private final MercadoRepository mercadoRepository;

    public MercadoService(MercadoRepository mercadoRepository) {
        this.mercadoRepository = mercadoRepository;
    }

    public void validar (Mercado mercado){
        if(mercado == null || vazio(mercado.getNome()) || vazio(mercado.getEndereco())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Nome e endereço do mercado são obrigatórios ");
        }
    }

    private boolean vazio(String texto) {
        return texto == null || texto.isBlank();
    }

    @Transactional
    public Mercado criar (Mercado mercado){
        validar(mercado);
        if (mercadoRepository.existsByNomeIgnoreCaseAndEnderecoIgnoreCase(mercado.getNome().trim(), mercado.getEndereco().trim())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Mercado já cadastrado");
        }
        return mercadoRepository.save(mercado);
    }

    public List<Mercado> listar(){
        return mercadoRepository.findAll();
    }

    public List<Mercado> buscarPorNome(String nome){
        if(nome == null || nome.isBlank()){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Informe um nome para a busca");
        }
        return mercadoRepository.findByNomeContainingIgnoreCase(nome.trim());
    }

    public Mercado buscarPorId(Integer id){
        return mercadoRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "Mercado não encontrado"));
    }

    @Transactional
    public Mercado atualizar (Integer id, Mercado att){
        validar(att);
        Mercado existe = buscarPorId(id);
        existe.setNome(att.getNome().trim());
        existe.setEndereco(att.getEndereco().trim());
        return  mercadoRepository.save(existe);
    }

    @Transactional
    public void deletar (Integer id){
        buscarPorId(id);
        mercadoRepository.deleteById(id);

    }
}
