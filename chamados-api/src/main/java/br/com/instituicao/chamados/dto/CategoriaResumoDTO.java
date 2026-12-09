package br.com.instituicao.chamados.dto;

import br.com.instituicao.chamados.entity.Categoria;

/** Representação reduzida da categoria, usada dentro da resposta do chamado. */
public record CategoriaResumoDTO(Long id, String nome) {

    public static CategoriaResumoDTO fromEntity(Categoria categoria) {
        return new CategoriaResumoDTO(categoria.getId(), categoria.getNome());
    }
}
