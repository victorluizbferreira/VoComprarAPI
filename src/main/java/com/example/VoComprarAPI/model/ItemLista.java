package com.example.VoComprarAPI.model;

import jakarta.persistence.*;

@Entity
public class ItemLista {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_item_lista")
    private Integer id;
    @Column(name = "qtd_item")
    private Integer qtdItem;
    @ManyToOne
    @JoinColumn (name = "id_lista", nullable = false)
    private Lista lista;
    @ManyToOne
    @JoinColumn (name = "id_produto", nullable = false)
    private Produto produto;

    public ItemLista(Integer qtdItem, Lista lista, Produto produto) {
        this.qtdItem = qtdItem;
        this.lista = lista;
        this.produto = produto;
    }

    public ItemLista() {
    }

    public Integer getId() {
        return id;
    }

    public Integer getQtdItem() {
        return qtdItem;
    }

    public void setQtdItem(Integer qtdItem) {
        this.qtdItem = qtdItem;
    }

    public Lista getLista() {
        return lista;
    }

    public void setLista(Lista lista) {
        this.lista = lista;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }
}
