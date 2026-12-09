package br.com.instituicao.chamados.dto;

import br.com.instituicao.chamados.entity.Categoria;

public record CategoriaResponseDTO(Long id, String nome, String descricao) {

    public static CategoriaResponseDTO fromEntity(Categoria categoria) {
        return new CategoriaResponseDTO(categoria.getId(), categoria.getNome(), categoria.getDescricao());
    }
}
