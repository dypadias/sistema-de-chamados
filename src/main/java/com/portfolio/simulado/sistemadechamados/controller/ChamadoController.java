package com.portfolio.simulado.sistemadechamados.controller;

import com.portfolio.simulado.sistemadechamados.model.Chamado;
import com.portfolio.simulado.sistemadechamados.service.ChamadoService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chamados") // Endpoint base para chamados
public class ChamadoController {

    @Autowired
    private ChamadoService chamadoService;

    /**
     * Endpoint para criar um novo chamado.
     * Precisamos saber QUEM (solicitanteId) está abrindo o chamado.
     */
    @PostMapping("/{solicitanteId}")
    public ResponseEntity<Chamado> criarChamado(
            @RequestBody Chamado chamado, // O JSON do chamado (titulo, descricao)
            @PathVariable Long solicitanteId) { // O ID da URL

        Chamado novoChamado = chamadoService.criarChamado(chamado, solicitanteId);
        return new ResponseEntity<>(novoChamado, HttpStatus.CREATED);
    }

    // Endpoint para LER todos os chamados
    // GET http://localhost:8081/api/chamados
    @GetMapping
    public ResponseEntity<List<Chamado>> listarChamados() {
        List<Chamado> chamados = chamadoService.listarTodosChamados();
        return new ResponseEntity<>(chamados, HttpStatus.OK);
    }

    // Endpoint para ATUALIZAR um chamado (atribuir técnico)
    // PUT http://localhost:8081/api/chamados/1/atribuir/2
    @PutMapping("/{chamadoId}/atribuir/{tecnicoId}")
    public ResponseEntity<Chamado> atribuirChamado(
            @PathVariable Long chamadoId,
            @PathVariable Long tecnicoId) {

        Chamado chamadoAtualizado = chamadoService.atribuirTecnico(chamadoId, tecnicoId);
        return new ResponseEntity<>(chamadoAtualizado, HttpStatus.OK);
    }

    // Endpoint para LER um chamado específico pelo ID
    // GET http://localhost:8081/api/chamados/1
    @GetMapping("/{chamadoId}")
    public ResponseEntity<Chamado> buscarChamadoPorId(@PathVariable Long chamadoId) {
        Chamado chamado = chamadoService.buscarChamadoPorId(chamadoId);
        return new ResponseEntity<>(chamado, HttpStatus.OK);
    }

    // Endpoint para DELETAR um chamado pelo ID
    // DELETE http://localhost:8081/api/chamados/1
    @DeleteMapping("/{chamadoId}")
    public ResponseEntity<Void> deletarChamadoPorId(@PathVariable Long chamadoId) {
        chamadoService.deletarChamadoPorId(chamadoId);

        // Respostas DELETE bem-sucedidas geralmente retornam 204 No Content
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}