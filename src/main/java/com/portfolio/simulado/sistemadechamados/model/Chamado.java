package com.portfolio.simulado.sistemadechamados.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "chamados") // O Hibernate/JPA vai criar esta tabela
public class Chamado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;

    @Column
    private String descricao;

    @Column(name = "data_abertura") // O 'name' mapeia para o nome da coluna no SQL
    private LocalDateTime dataAbertura;

    @Column(name = "data_fechamento")
    private LocalDateTime dataFechamento;

    @Column(nullable = false)
    private String status; // (ABERTO, EM_ANDAMENTO, FECHADO)

    @Column(nullable = false)
    private String prioridade; // (BAIXA, MEDIA, ALTA)

    // --- RELACIONAMENTOS ---

    // Muitos-para-Um: Muitos chamados podem ser de UM solicitante.
    @ManyToOne
    @JoinColumn(name = "solicitante_id", nullable = false)
    private Usuario solicitante;

    // Muitos-para-Um: Muitos chamados podem ser de UM técnico.
    @ManyToOne
    @JoinColumn(name = "tecnico_id") // Pode ser nulo
    private Usuario tecnico;

    // --- LÓGICA DE NEGÓCIO (Bom Padrão) ---

    @PrePersist // Antes de salvar um novo chamado, execute este método
    public void aoCriar() {
        this.dataAbertura = LocalDateTime.now(); // Define a data de abertura
        this.status = "ABERTO"; // Garante que o status inicial é ABERTO
    }

    // --- Getters e Setters ---
    // (Necessários para o JPA e para o Spring)

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDateTime getDataAbertura() {
        return dataAbertura;
    }

    public void setDataAbertura(LocalDateTime dataAbertura) {
        this.dataAbertura = dataAbertura;
    }

    public LocalDateTime getDataFechamento() {
        return dataFechamento;
    }

    public void setDataFechamento(LocalDateTime dataFechamento) {
        this.dataFechamento = dataFechamento;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(String prioridade) {
        this.prioridade = prioridade;
    }

    public Usuario getSolicitante() {
        return solicitante;
    }

    public void setSolicitante(Usuario solicitante) {
        this.solicitante = solicitante;
    }

    public Usuario getTecnico() {
        return tecnico;
    }

    public void setTecnico(Usuario tecnico) {
        this.tecnico = tecnico;
    }
}