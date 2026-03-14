package com.fag.lucasmartins.arquitetura_software.mapper;

import com.fag.lucasmartins.arquitetura_software.model.Produto;
import com.fag.lucasmartins.arquitetura_software.view.dto.ProdutoDTO;

public class ProdutoDTOMapper {

    public static Produto toModel(ProdutoDTO dto) {
        return new Produto(
                dto.getNome(),
                dto.getEstoque(),
                dto.getPreco()
        );
    }
}
