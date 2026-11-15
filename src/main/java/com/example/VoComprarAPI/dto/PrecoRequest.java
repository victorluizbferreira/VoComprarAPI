package com.example.VoComprarAPI.dto;

import java.math.BigDecimal;

public class PrecoRequest {
    private BigDecimal valor;
    private Integer produtoId;
    private Integer mercadoId;


    public PrecoRequest() {
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public Integer getProdutoId() {
        return produtoId;
    }

    public void setProdutoId(Integer produtoId) {
        this.produtoId = produtoId;
    }

    public Integer getMercadoId() {
        return mercadoId;
    }

    public void setMercadoId(Integer mercadoId) {
        this.mercadoId = mercadoId;
    }
}
