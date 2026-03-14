package com.fag.lucasmartins.arquitetura_software.repository.mapper;

import com.fag.lucasmartins.arquitetura_software.model.Produto;
import com.fag.lucasmartins.arquitetura_software.repository.entity.ProdutoEntity;

public class ProdutoEntityMapper {

    public static ProdutoEntity toEntity(Produto produto) {

        ProdutoEntity entity = new ProdutoEntity();

        entity.setNome(produto.getNome());
        entity.setPreco(produto.getPreco());
        entity.setPrecoFinal(produto.getPrecoFinal());
        entity.setEstoque(produto.getEstoque());

        return entity;
    }
}
