package br.com.instituicao.chamados.service;

import br.com.instituicao.chamados.dto.ChamadoRequestDTO;
import br.com.instituicao.chamados.dto.ChamadoResponseDTO;
import br.com.instituicao.chamados.dto.ChamadoUpdateDTO;
import br.com.instituicao.chamados.entity.Categoria;
import br.com.instituicao.chamados.entity.Chamado;
import br.com.instituicao.chamados.entity.StatusChamado;
import br.com.instituicao.chamados.exception.RecursoNaoEncontradoException;
import br.com.instituicao.chamados.repository.ChamadoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class ChamadoService {

    private final ChamadoRepository chamadoRepository;
    private final CategoriaService categoriaService;

    public ChamadoService(ChamadoRepository chamadoRepository, CategoriaService categoriaService) {
        this.chamadoRepository = chamadoRepository;
        this.categoriaService = categoriaService;
    }

    @Transactional
    public ChamadoResponseDTO cadastrar(ChamadoRequestDTO dto) {
        Categoria categoria = categoriaService.buscarEntidade(dto.categoriaId());

        Chamado chamado = new Chamado();
        chamado.setTitulo(dto.titulo().trim());
        chamado.setDescricao(dto.descricao());
        chamado.setLocal(dto.local().trim());
        chamado.setPrioridade(dto.prioridade());
        chamado.setCategoria(categoria);

        // Regras de negócio: status inicial e data de abertura definidos pela aplicação
        chamado.setStatus(StatusChamado.ABERTO);
        chamado.setDataAbertura(LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS));

        return ChamadoResponseDTO.fromEntity(chamadoRepository.save(chamado));
    }

    @Transactional(readOnly = true)
    public List<ChamadoResponseDTO> listar() {
        return chamadoRepository.findAll().stream()
                .map(ChamadoResponseDTO::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public ChamadoResponseDTO buscarPorId(Long id) {
        return ChamadoResponseDTO.fromEntity(buscarEntidade(id));
    }

    @Transactional
    public ChamadoResponseDTO atualizar(Long id, ChamadoUpdateDTO dto) {
        Chamado chamado = buscarEntidade(id);
        Categoria categoria = categoriaService.buscarEntidade(dto.categoriaId());

        // Id e data de abertura NÃO são alterados (preservados)
        chamado.setTitulo(dto.titulo().trim());
        chamado.setDescricao(dto.descricao());
        chamado.setLocal(dto.local().trim());
        chamado.setPrioridade(dto.prioridade());
        chamado.setStatus(dto.status());
        chamado.setCategoria(categoria);

        return ChamadoResponseDTO.fromEntity(chamadoRepository.save(chamado));
    }

    @Transactional
    public void excluir(Long id) {
        Chamado chamado = buscarEntidade(id);
        chamadoRepository.delete(chamado);
    }

    private Chamado buscarEntidade(Long id) {
        return chamadoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Chamado não encontrado com id " + id));
    }
}
