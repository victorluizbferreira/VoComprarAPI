package com.example.VoComprarAPI.model;

import jakarta.persistence.*;

@Entity
public class Mercado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "nome_mercado", nullable = false)
    private String nome;
    @Column(name = "endereco_mercado", nullable = false)
    private String endereco;

    public Mercado(String nome, String endereco) {
        this.nome = nome;
        this.endereco = endereco;
    }

    public Mercado() {
    }

    public Integer getId_mercado() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }
}
