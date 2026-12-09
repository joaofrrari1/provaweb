package br.com.instituicao.chamados.controller;

import br.com.instituicao.chamados.dto.ChamadoRequestDTO;
import br.com.instituicao.chamados.dto.ChamadoResponseDTO;
import br.com.instituicao.chamados.dto.ChamadoUpdateDTO;
import br.com.instituicao.chamados.service.ChamadoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/chamados")
public class ChamadoController {

    private final ChamadoService chamadoService;

    public ChamadoController(ChamadoService chamadoService) {
        this.chamadoService = chamadoService;
    }

    /** POST /chamados -> 201 Created | 400 dados inválidos | 404 categoria inexistente */
    @PostMapping
    public ResponseEntity<ChamadoResponseDTO> cadastrar(@RequestBody @Valid ChamadoRequestDTO dto) {
        ChamadoResponseDTO criado = chamadoService.cadastrar(dto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(criado.id()).toUri();
        return ResponseEntity.created(location).body(criado);
    }

    /** GET /chamados -> 200 OK (lista vazia se não houver chamados) */
    @GetMapping
    public ResponseEntity<List<ChamadoResponseDTO>> listar() {
        return ResponseEntity.ok(chamadoService.listar());
    }

    /** GET /chamados/{id} -> 200 OK | 404 Not Found */
    @GetMapping("/{id}")
    public ResponseEntity<ChamadoResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(chamadoService.buscarPorId(id));
    }

    /** PUT /chamados/{id} -> 200 OK | 400 dados inválidos | 404 chamado ou categoria inexistente */
    @PutMapping("/{id}")
    public ResponseEntity<ChamadoResponseDTO> atualizar(@PathVariable Long id,
                                                        @RequestBody @Valid ChamadoUpdateDTO dto) {
        return ResponseEntity.ok(chamadoService.atualizar(id, dto));
    }

    /** DELETE /chamados/{id} -> 204 No Content | 404 Not Found */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        chamadoService.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
