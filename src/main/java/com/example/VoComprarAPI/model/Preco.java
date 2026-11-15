package com.example.VoComprarAPI.model;

import jakarta.persistence.*;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
//PARA N TER MAIS DE UM PRECO NO MESMO PRODUTO DO MESMO MERCADO
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"id_produto", "id_mercado"}))
public class Preco {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (name = "id_preco")
    private Integer id;
    @Column(name = "preco_produto", nullable = false)
    private BigDecimal valor;
    //DATA DE ALTERACAO DE VALORES E ATUALIZADA TODAS AS VEZES QUE TIVER UM UPDATE
    @UpdateTimestamp
    @Column (name = "data_alteracao", nullable = false, updatable = true)
    private LocalDateTime dataAlteracao;
    //FK DE PRODUTO
    @ManyToOne
    @JoinColumn (name = "id_produto", nullable = false)
    private Produto produto;
    //FK DE MERCADO
    @ManyToOne
    @JoinColumn(name = "id_mercado", nullable = false)
    private Mercado mercado;

    public Preco(BigDecimal valor, Produto produto, Mercado mercado) {
        this.valor = valor;
        this.produto = produto;
        this.mercado = mercado;
    }

    public Preco() {
    }

    public Integer getId() {
        return id;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public LocalDateTime getDataAlteracao() {
        return dataAlteracao;
    }


    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public Mercado getMercado() {
        return mercado;
    }

    public void setMercado(Mercado mercado) {
        this.mercado = mercado;
    }
}
