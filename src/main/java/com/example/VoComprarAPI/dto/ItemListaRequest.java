package com.example.VoComprarAPI.dto;

public class ItemListaRequest {
    private Integer produtoId;
    private Integer quantidade;

    public ItemListaRequest() {
    }

    public Integer getProdutoId() {
        return produtoId;
    }

    public void setProdutoId(Integer produtoId) {
        this.produtoId = produtoId;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }
}
