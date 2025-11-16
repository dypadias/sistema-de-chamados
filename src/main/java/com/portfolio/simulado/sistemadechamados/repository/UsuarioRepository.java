package com.portfolio.simulado.sistemadechamados.repository;

import com.portfolio.simulado.sistemadechamados.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Diz ao Spring que esta é uma interface de acesso a dados
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // JpaRepository<ClasseModelo, TipoDaChavePrimaria>

    // Com esta linha, o Spring magicamente cria o método:
    // "SELECT * FROM usuarios WHERE email = ?"
    Usuario findByEmail(String email);
}