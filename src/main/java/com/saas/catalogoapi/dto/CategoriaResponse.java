package com.saas.catalogoapi.dto;

public record CategoriaResponse(
        Long id,
        String nome,
        String descricao
) {
}