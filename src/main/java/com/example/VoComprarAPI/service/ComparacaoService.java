package com.example.VoComprarAPI.service;

import com.example.VoComprarAPI.dto.MercadoComparacao;
import com.example.VoComprarAPI.dto.ItemComparacao;
import com.example.VoComprarAPI.model.ItemLista;
import com.example.VoComprarAPI.model.Mercado;
import com.example.VoComprarAPI.model.Preco;
import com.example.VoComprarAPI.repository.ItemListaRepository;
import com.example.VoComprarAPI.repository.ListaRepository;
import com.example.VoComprarAPI.repository.MercadoRepository;
import com.example.VoComprarAPI.repository.PrecoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class ComparacaoService {
    private final ListaRepository listaRepository;
    private final ItemListaRepository itemListaRepository;
    private final MercadoRepository mercadoRepository;
    private final PrecoRepository precoRepository;

    public ComparacaoService(ListaRepository listaRepository,
                             ItemListaRepository itemListaRepository,
                             MercadoRepository mercadoRepository,
                             PrecoRepository precoRepository) {
        this.listaRepository = listaRepository;
        this.itemListaRepository = itemListaRepository;
        this.mercadoRepository = mercadoRepository;
        this.precoRepository = precoRepository;
    }

    // compara a lista em todos os mercados, do mais barato pro mais caro
    public List<MercadoComparacao> compararTodos(Integer listaId) {
        List<ItemLista> itensLista = buscarItens(listaId);

        List<MercadoComparacao> resultado = new ArrayList<>();
        for (Mercado mercado : mercadoRepository.findAll()) {
            resultado.add(calcular(mercado, itensLista));
        }

        // menos itens faltando primeiro, depois menor total
        resultado.sort(Comparator
                .comparingInt(MercadoComparacao::getItensFaltando)
                .thenComparing(MercadoComparacao::getTotal));
        return resultado;
    }

    // compara a lista em um mercado só
    public MercadoComparacao compararUm(Integer listaId, Integer mercadoId) {
        List<ItemLista> itensLista = buscarItens(listaId);
        Mercado mercado = mercadoRepository.findById(mercadoId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Mercado não encontrado"));
        return calcular(mercado, itensLista);
    }

    private List<ItemLista> buscarItens(Integer listaId) {
        if (!listaRepository.existsById(listaId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Lista não encontrada");
        }
        return itemListaRepository.findByListaId(listaId);
    }


    private MercadoComparacao calcular(Mercado mercado, List<ItemLista> itensLista) {
        MercadoComparacao comparacao = new MercadoComparacao();
        comparacao.setMercadoId(mercado.getId());
        comparacao.setMercadoNome(mercado.getNome());

        BigDecimal total = BigDecimal.ZERO;
        int faltando = 0;

        for (ItemLista item : itensLista) {
            ItemComparacao ic = new ItemComparacao();
            ic.setProdutoId(item.getProduto().getId());
            ic.setProdutoNome(item.getProduto().getNome());
            ic.setQuantidade(item.getQtdItem());

            Optional<Preco> preco = precoRepository
                    .findByProdutoIdAndMercadoId(item.getProduto().getId(), mercado.getId());

            if (preco.isPresent()) {
                BigDecimal unitario = preco.get().getValor();
                BigDecimal subtotal = unitario.multiply(BigDecimal.valueOf(item.getQtdItem()));
                ic.setPrecoUnitario(unitario);
                ic.setSubtotal(subtotal);
                ic.setDisponivel(true);
                total = total.add(subtotal);
            } else {
                ic.setDisponivel(false);   // preço e subtotal ficam null
                faltando++;
            }
            comparacao.getItens().add(ic);
        }

        comparacao.setTotal(total);
        comparacao.setItensFaltando(faltando);
        return comparacao;
    }
}