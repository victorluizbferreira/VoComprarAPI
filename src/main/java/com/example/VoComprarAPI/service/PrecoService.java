package com.example.VoComprarAPI.service;

import com.example.VoComprarAPI.dto.PrecoRequest;
import com.example.VoComprarAPI.model.Mercado;
import com.example.VoComprarAPI.model.Preco;
import com.example.VoComprarAPI.model.Produto;
import com.example.VoComprarAPI.repository.MercadoRepository;
import com.example.VoComprarAPI.repository.PrecoRepository;
import com.example.VoComprarAPI.repository.ProdutoRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

@Service
public class PrecoService {
    private final PrecoRepository precoRepository;
    private final ProdutoRepository produtoRepository;
    private final MercadoRepository mercadoRepository;

    public PrecoService(PrecoRepository precoRepository, ProdutoRepository produtoRepository, MercadoRepository mercadoRepository) {
        this.precoRepository = precoRepository;
        this.produtoRepository = produtoRepository;
        this.mercadoRepository = mercadoRepository;
    }

    @Transactional
    public Preco salvar(PrecoRequest request){
        if(request.getValor() == null || request.getValor().compareTo(BigDecimal.ZERO) <=0){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "O valor do produto deve ser positivo e não pode ser nulo");
        }

         if(request.getMercadoId() == null || request.getProdutoId() ==null){
             throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Obrigatorio informar o ID do produt oe do mercado para colocar o valor");
         }
        Produto produto = produtoRepository.findById(request.getProdutoId()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Produto não emcontreado"));
        Mercado mercado = mercadoRepository.findById(request.getMercadoId()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Mercado não encontrado"));


        Preco preco = precoRepository.findByProdutoIdAndMercadoId(produto.getId(), mercado.getId_mercado())
                .orElseGet(() -> new Preco(request.getValor(),produto, mercado));

        preco.setValor(request.getValor());
        return precoRepository.save(preco);
    }

    public Preco buscarPorId (Integer id){
        return precoRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Preço não encontrado"));

    }

    public List<Preco> listaPrecosPeloIdProduto(Integer produtoId) {
        return precoRepository.findByProdutoId(produtoId);
    }

    @Transactional
    public void deleter (Integer id){
        buscarPorId(id);
        precoRepository.deleteById(id);
    }
}
