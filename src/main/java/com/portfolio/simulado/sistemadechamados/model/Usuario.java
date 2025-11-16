
package com.portfolio.simulado.sistemadechamados.model;

import jakarta.persistence.*; // Pacote padrão do JPA (Java Persistence API)

@Entity // Diz ao JPA: "Esta classe é uma tabela"
@Table(name = "usuarios") // Diz o nome exato da tabela que criamos no SQL
public class Usuario {

    @Id // Marca como Chave Primária
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Usa o "SERIAL" do PostgreSQL
    private Long id;

    @Column(nullable = false) // Coluna não pode ser nula
    private String nome;

    @Column(nullable = false, unique = true) // Não pode ser nulo e é único
    private String email;

    @Column(nullable = false)
    private String senha;

    @Column(nullable = false)
    private String perfil; // (ADMIN, TECNICO, FUNCIONARIO)

    // --- Getters e Setters ---
    // (O JPA precisa deles para funcionar)

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getPerfil() {
        return perfil;
    }

    public void setPerfil(String perfil) {
        this.perfil = perfil;
    }
}
