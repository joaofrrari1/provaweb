package br.com.instituicao.chamados.dto;

import br.com.instituicao.chamados.entity.Categoria;

public record CategoriaResumoDTO(Long id, String nome) {

    public static CategoriaResumoDTO fromEntity(Categoria categoria) {
        return new CategoriaResumoDTO(categoria.getId(), categoria.getNome());
    }
}
