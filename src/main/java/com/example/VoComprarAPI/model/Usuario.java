package com.example.VoComprarAPI.model;

import jakarta.persistence.*; //IMPORTA TUDO

@Entity
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //AUTOGENERATE PARA O ID
    @Column (name = "id_usuario")
    private Integer id;

    @Column (name = "nome_usuario", nullable = false)
    private String nome;

    public Usuario(String nome) {
        this.nome = nome;
    }

    public Usuario() {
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
}
