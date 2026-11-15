package com.example.VoComprarAPI.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
public class Lista {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "nome_lista")
    private String nome;
    //DATA DE CRIACAO DA LISTA PREENCIDA AUTOMATICA E SEM A POSSIBILIDADE DE ALTERACA ODE DATA VIA UPDATE
    // (TALVEZ TER ALGUM JEITO DE QUANDO FOR ALTERADA APARECER DATA DE ALTERACAO AO INVES DE DATA DE CRIACAO.
    // TIPO"ULTIMA ALTERACAO FEITA EM **/**/****") TODO VER DPS O Q FICA MELHOR
    @CreationTimestamp
    @Column(name= "data_criacao", nullable =false, updatable = false)
    private LocalDateTime dataCriacao;
    //FAZENDO A FK DO ID DE USUARIO PARA A  LISTA
    @ManyToOne
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    public Lista(String nome, Usuario usuario) {
        this.nome = nome;
        this.usuario = usuario;
    }

    public Lista() {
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

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}
