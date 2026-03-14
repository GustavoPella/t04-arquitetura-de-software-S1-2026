package com.fag.lucasmartins.arquitetura_software.repository.entity;

public class ProdutoEntity {

    private Long id;
    private String nome;
    private Double preco;
    private Double precoFinal;
    private Integer estoque;

    public ProdutoEntity() {
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public Double getPreco() {
        return preco;
    }

    public Double getPrecoFinal() {
        return precoFinal;
    }

    public Integer getEstoque() {
        return estoque;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public void setPrecoFinal(Double precoFinal) {
        this.precoFinal = precoFinal;
    }

    public void setEstoque(Integer estoque) {
        this.estoque = estoque;
    }
}
