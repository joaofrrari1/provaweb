package br.com.instituicao.chamados.service;

import br.com.instituicao.chamados.dto.CategoriaRequestDTO;
import br.com.instituicao.chamados.dto.CategoriaResponseDTO;
import br.com.instituicao.chamados.entity.Categoria;
import br.com.instituicao.chamados.exception.RecursoNaoEncontradoException;
import br.com.instituicao.chamados.repository.CategoriaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @Transactional
    public CategoriaResponseDTO cadastrar(CategoriaRequestDTO dto) {
        Categoria categoria = new Categoria(dto.nome().trim(), dto.descricao());
        return CategoriaResponseDTO.fromEntity(categoriaRepository.save(categoria));
    }

    @Transactional(readOnly = true)
    public List<CategoriaResponseDTO> listar() {
        return categoriaRepository.findAll().stream()
                .map(CategoriaResponseDTO::fromEntity)
                .toList();
    }

    /** Usado por outros serviços: garante que a categoria existe ou lança 404. */
    @Transactional(readOnly = true)
    public Categoria buscarEntidade(Long id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrada com id " + id));
    }
}
