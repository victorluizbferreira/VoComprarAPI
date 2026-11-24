package com.example.VoComprarAPI.dto;

public class ListaRequest {
    private Integer usuarioId;
    private String nome;

    public ListaRequest() {
    }

    public Integer getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Integer usuarioId) {
        this.usuarioId = usuarioId;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
