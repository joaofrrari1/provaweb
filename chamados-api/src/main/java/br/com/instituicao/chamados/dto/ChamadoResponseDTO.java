package br.com.instituicao.chamados.dto;

import br.com.instituicao.chamados.entity.Chamado;
import br.com.instituicao.chamados.entity.Prioridade;
import br.com.instituicao.chamados.entity.StatusChamado;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public record ChamadoResponseDTO(
        Long id,
        String titulo,
        String descricao,
        String local,
        Prioridade prioridade,
        StatusChamado status,
        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
        LocalDateTime dataAbertura,
        CategoriaResumoDTO categoria
) {

    public static ChamadoResponseDTO fromEntity(Chamado chamado) {
        return new ChamadoResponseDTO(
                chamado.getId(),
                chamado.getTitulo(),
                chamado.getDescricao(),
                chamado.getLocal(),
                chamado.getPrioridade(),
                chamado.getStatus(),
                chamado.getDataAbertura(),
                CategoriaResumoDTO.fromEntity(chamado.getCategoria())
        );
    }
}
