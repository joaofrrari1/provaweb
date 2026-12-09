package br.com.instituicao.chamados.repository;

import br.com.instituicao.chamados.entity.Chamado;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ChamadoRepository extends JpaRepository<Chamado, Long> {

    /** Carrega a categoria junto (evita o problema N+1 na listagem). */
    @Override
    @EntityGraph(attributePaths = "categoria")
    List<Chamado> findAll();

    @Override
    @EntityGraph(attributePaths = "categoria")
    Optional<Chamado> findById(Long id);
}
