package com.example.VoComprarAPI.service;

import com.example.VoComprarAPI.model.Mercado;
import com.example.VoComprarAPI.repository.MercadoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MercadoService {
    private final MercadoRepository mercadoRepository;

    public MercadoService(MercadoRepository mercadoRepository) {
        this.mercadoRepository = mercadoRepository;
    }

    public Mercado criar (Mercado mercado){
        return mercadoRepository.save(mercado);
    }

    public List<Mercado> listar(){
        return mercadoRepository.findAll();
    }

    public List<Mercado> buscarPorNome(String nome){
        return mercadoRepository.findByNomeContainingIgnoreCase(nome.trim());
    }

    public Mercado buscarPorId(Integer id){
        return mercadoRepository.findById(id).orElseThrow(()-> new RuntimeException("Mercado não encontrado"));
    }

    public Mercado atualizar (Integer id, Mercado att){
        Mercado existe = buscarPorId(id);
        existe.setNome(att.getNome());
        existe.setEndereco(att.getEndereco());
        return  mercadoRepository.save(existe);

    }
}
