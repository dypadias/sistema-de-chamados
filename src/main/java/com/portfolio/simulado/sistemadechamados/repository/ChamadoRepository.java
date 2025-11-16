package com.portfolio.simulado.sistemadechamados.repository;

import com.portfolio.simulado.sistemadechamados.model.Chamado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChamadoRepository extends JpaRepository<Chamado, Long> {
    // Por enquanto, não precisamos de métodos customizados.
    // O JpaRepository já nos dá:
    // - save()
    // - findById()
    // - findAll()
    // - deleteById()
}