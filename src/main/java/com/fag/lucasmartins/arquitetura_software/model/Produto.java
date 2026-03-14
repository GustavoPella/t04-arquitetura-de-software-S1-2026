package com.fag.lucasmartins.arquitetura_software.model;

public class Produto {

    private final String nome;
    private final Integer estoque;
    private final Double preco;
    private Double precoFinal;

    public Produto(String nome, Integer estoque, Double preco) {
        this.nome = nome;
        this.estoque = estoque;
        this.preco = preco;

        validarProdutoPremium();
        aplicarDescontoAtacado();
    }

    private void validarProdutoPremium() {
        if (nome != null && nome.toLowerCase().contains("premium")) {
            if (preco < 100.0) {
                throw new RuntimeException("Produtos Premium não podem custar menos de R$ 100,00.");
            }
        }
    }

    private void aplicarDescontoAtacado() {
        this.precoFinal = preco;

        if (estoque != null && estoque >= 50) {
            precoFinal = preco - (preco * 0.10);
        }
    }

    public String getNome() {
        return nome;
    }

    public Integer getEstoque() {
        return estoque;
    }

    public Double getPreco() {
        return preco;
    }

    public Double getPrecoFinal() {
        return precoFinal;
    }
}
