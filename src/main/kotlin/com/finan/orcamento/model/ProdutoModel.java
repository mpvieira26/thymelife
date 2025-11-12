package com.finan.orcamento.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

@Entity
@Table(name="produto")
public class ProdutoModel implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="nome_produto", nullable=false)
    private String nomeProduto;

    @Column(name="codigo_produto", nullable=false, unique=true)
    private String codigoProduto;

    @Column(name="tamanho")
    private String tamanho;

    @Column(name="preco")
    private BigDecimal preco;

    public ProdutoModel() {}

    public ProdutoModel(Long id, String nomeProduto, String codigoProduto, String tamanho, BigDecimal preco) {
        this.id = id;
        this.nomeProduto = nomeProduto;
        this.codigoProduto = codigoProduto;
        this.tamanho = tamanho;
        this.preco = preco;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNomeProduto() { return nomeProduto; }
    public void setNomeProduto(String nomeProduto) { this.nomeProduto = nomeProduto; }

    public String getCodigoProduto() { return codigoProduto; }
    public void setCodigoProduto(String codigoProduto) { this.codigoProduto = codigoProduto; }

    public String getTamanho() { return tamanho; }
    public void setTamanho(String tamanho) { this.tamanho = tamanho; }

    public BigDecimal getPreco() { return preco; }
    public void setPreco(BigDecimal preco) { this.preco = preco; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ProdutoModel)) return false;
        ProdutoModel that = (ProdutoModel) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}