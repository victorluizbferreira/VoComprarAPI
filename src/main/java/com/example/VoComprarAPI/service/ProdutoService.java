package com.example.VoComprarAPI.service;

import com.example.VoComprarAPI.model.Produto;
import com.example.VoComprarAPI.repository.ProdutoRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ProdutoService {
    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    private void validar(Produto produto){
        if (produto == null || vazio(produto.getNome()) || vazio(produto.getMarca()) || vazio(produto.getCategoria())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Nome, marca e categoria são obrigatórios");
        }
    }

    private boolean vazio(String texto) {
        return texto == null || texto.isBlank();
    }

    @Transactional
    public Produto adicionar(Produto produto){
        validar(produto);
//        if (produtoRepository.existsByNomeIgnoreCaseAndMarcaIgnoreCaseAndCategoriaIgnoreCase(
//                produto.getNome().trim(), produto.getMarca().trim(), produto.getCategoria().trim())) {
//            throw new ResponseStatusException(HttpStatus.CONFLICT, "Produto já cadastrado");
//        }

        return produtoRepository.save(produto);
    }

    public List <Produto> listar(){
        return produtoRepository.findAll();
    }

    public Produto buscarPorId(Integer id){
        return produtoRepository.findById(id).orElseThrow(()-> new RuntimeException("Não foi possivel achar o produto"));
    }

    public List <Produto> buscarPorNome(String nome){
        return produtoRepository.findByNomeContainingIgnoreCase(nome.trim());
    }

    public List<Produto> buscarPorCategoria(String categoria){
        return produtoRepository.findByCategoria(categoria.trim());

    }

    public Produto atualizar(Integer id, Produto att){
        validar(att);
        Produto existe = buscarPorId(id);
        existe.setNome(att.getNome());
        existe.setMarca(att.getMarca());
        existe.setCategoria(att.getCategoria());
        return produtoRepository.save(existe);
    }

    public void deletar(Integer id){
        buscarPorId(id);
        produtoRepository.deleteById(id);

    }
}
