package com.example.VoComprarAPI.dto;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class MercadoComparacao {
    private Integer mercadoId;
    private String mercadoNome;
    private BigDecimal total = BigDecimal.ZERO;
    private int itensFaltando;
    private List<ItemComparacao> itens = new ArrayList<>();

    public MercadoComparacao() { }

    public Integer getMercadoId() {
        return mercadoId;
    }

    public void setMercadoId(Integer mercadoId) {
        this.mercadoId = mercadoId;
    }

    public String getMercadoNome() {
        return mercadoNome;
    }

    public void setMercadoNome(String mercadoNome) {
        this.mercadoNome = mercadoNome;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public int getItensFaltando() {
        return itensFaltando;
    }

    public void setItensFaltando(int itensFaltando) {
        this.itensFaltando = itensFaltando;
    }

    public List<ItemComparacao> getItens() {
        return itens;
    }

    public void setItens(List<ItemComparacao> itens) {
        this.itens = itens;
    }
}