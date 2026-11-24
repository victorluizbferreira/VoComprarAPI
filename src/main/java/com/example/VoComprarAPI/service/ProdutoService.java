package com.example.VoComprarAPI.service;

import com.example.VoComprarAPI.model.Produto;
import com.example.VoComprarAPI.repository.ProdutoRepository;
import org.springframework.transaction.annotation.Transactional;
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
    public Produto criar(Produto produto){
        validar(produto);
        if (produtoRepository.existsByNomeIgnoreCaseAndMarcaIgnoreCaseAndCategoriaIgnoreCase(
                produto.getNome().trim(), produto.getMarca().trim(), produto.getCategoria().trim())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Produto já cadastrado");
        }

        return produtoRepository.save(produto);
    }

    public List <Produto> listar(){
        return produtoRepository.findAll();
    }

    public Produto buscarPorId(Integer id){
        return produtoRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto não encontrado"));
    }

    public List <Produto> buscarPorNome(String nome){
        if (nome == null || nome.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Informe um nome para a busca");
        }
        return produtoRepository.findByNomeContainingIgnoreCase(nome.trim());
    }

    //TA FUNCIONANDO LEGAL MAS NO CASO DA CATEGORIA TER ACENTO TEM Q COLOCAR O ACESSENTO, SE PA NO MYSQL DA PRA RESOLVER ISSO
    public List<Produto> buscarPorCategoria(String categoria){
        if (categoria == null || categoria.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Informe uma categoria para a busca");
        }
        return produtoRepository.findByCategoriaIgnoreCase(categoria.trim());

    }

    @Transactional
    public Produto atualizar(Integer id, Produto att){
        validar(att);
        Produto existe = buscarPorId(id);
        existe.setNome(att.getNome().trim());
        existe.setMarca(att.getMarca().trim());
        existe.setCategoria(att.getCategoria().trim());
        return produtoRepository.save(existe);
    }

    @Transactional
    public void deletar(Integer id){
        buscarPorId(id);
        produtoRepository.deleteById(id);

    }
}
