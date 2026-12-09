package br.com.instituicao.chamados.dto;

import br.com.instituicao.chamados.entity.Prioridade;
import br.com.instituicao.chamados.entity.StatusChamado;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

/** Dados recebidos na atualização de um chamado. Id e data de abertura não são alteráveis. */
public record ChamadoUpdateDTO(

        @NotBlank(message = "O título é obrigatório")
        @Size(max = 150, message = "O título deve ter no máximo 150 caracteres")
        String titulo,

        @Size(max = 1000, message = "A descrição deve ter no máximo 1000 caracteres")
        String descricao,

        @NotBlank(message = "O local é obrigatório")
        @Size(max = 150, message = "O local deve ter no máximo 150 caracteres")
        String local,

        @NotNull(message = "A prioridade é obrigatória")
        Prioridade prioridade,

        @NotNull(message = "O status é obrigatório")
        StatusChamado status,

        @NotNull(message = "A categoria é obrigatória")
        @Positive(message = "O identificador da categoria deve ser positivo")
        Long categoriaId
) {
}
