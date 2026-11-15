package com.example.VoComprarAPI.model;

import jakarta.persistence.*;

@Entity
public class Produto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (name = "id_produto")
    private Integer id;
    @Column(name = "nome_produto", nullable = false)
    private String nome;
    @Column (name = "marca_produto", nullable = false)
    private String marca;
    @Column (name = "categoria_produto", nullable = false)
    private String categoria;

    public Produto(String nome, String marca, String categoria) {
        this.nome = nome;
        this.marca = marca;
        this.categoria = categoria;
    }

    public Produto() {
    }

    public Integer getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
}
