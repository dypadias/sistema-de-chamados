package com.portfolio.simulado.sistemadechamados.service;

import java.util.List;

import com.portfolio.simulado.sistemadechamados.model.Chamado;
import com.portfolio.simulado.sistemadechamados.model.Usuario;
import com.portfolio.simulado.sistemadechamados.repository.ChamadoRepository;
import com.portfolio.simulado.sistemadechamados.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ChamadoService {

    @Autowired
    private ChamadoRepository chamadoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository; // Precisamos dele para achar o solicitante

    // Método de Negócio: Criar um novo chamado
    public Chamado criarChamado(Chamado chamado, Long solicitanteId) {

        // 1. REGRA: Buscar o usuário solicitante no banco
        Usuario solicitante = usuarioRepository.findById(solicitanteId)
                .orElseThrow(() -> new RuntimeException("Erro: Usuário solicitante não encontrado."));

        // 2. REGRA: Anexar o usuário encontrado ao chamado
        chamado.setSolicitante(solicitante);

        // 3. O método @PrePersist no Chamado.java vai definir a data e o status
        // "ABERTO"

        // 4. Salvar o chamado no banco
        return chamadoRepository.save(chamado);

    }

    // Método de Negócio: Listar todos os chamados
    public List<Chamado> listarTodosChamados() {
        // O repository faz a mágica: "SELECT * FROM chamados"
        return chamadoRepository.findAll();
    }

    // Método de Negócio: Atribuir um técnico a um chamado
    public Chamado atribuirTecnico(Long chamadoId, Long tecnicoId) {

        // 1. REGRA: Buscar o chamado
        Chamado chamado = chamadoRepository.findById(chamadoId)
                .orElseThrow(() -> new RuntimeException("Erro: Chamado não encontrado."));

        // 2. REGRA: Buscar o técnico
        Usuario tecnico = usuarioRepository.findById(tecnicoId)
                .orElseThrow(() -> new RuntimeException("Erro: Técnico não encontrado."));

        // 3. REGRA: Validar se o usuário é mesmo um técnico
        if (!"TECNICO".equals(tecnico.getPerfil())) {
            throw new RuntimeException("Erro: Usuário " + tecnico.getNome() + " não é um TÉCNICO.");
        }

        // 4. REGRA: Atribuir o técnico e mudar o status
        chamado.setTecnico(tecnico);
        chamado.setStatus("EM_ANDAMENTO");

        // 5. Salvar a atualização no banco
        return chamadoRepository.save(chamado);
    }

    // Método de Negócio: Buscar um chamado pelo ID
    public Chamado buscarChamadoPorId(Long chamadoId) {
        return chamadoRepository.findById(chamadoId)
                .orElseThrow(() -> new RuntimeException("Erro: Chamado não encontrado."));
    }

    // Método de Negócio: Deletar um chamado pelo ID
    public void deletarChamadoPorId(Long chamadoId) {

        // 1. REGRA: Verificar se o chamado existe antes de deletar
        Chamado chamado = chamadoRepository.findById(chamadoId)
                .orElseThrow(() -> new RuntimeException("Erro: Chamado não encontrado."));

        // 2. Deletar
        chamadoRepository.delete(chamado);
    }
}