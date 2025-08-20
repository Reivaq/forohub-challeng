package com.example.demo.repository;

import com.example.demo.model.Topico;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface TopicoRepository extends JpaRepository<Topico, Long> {
    Optional<Topico> findByTituloAndMensaje(String titulo, String mensaje);

    Page<Topico> findByCursoIgnoreCase(String curso, Pageable pageable);

    @Query("SELECT t FROM Topico t WHERE FUNCTION('YEAR', t.fechaCreacion) = :anio")
    Page<Topico> findByAnio(int anio, Pageable pageable);

    @Query("SELECT t FROM Topico t " +
            "WHERE (:curso IS NULL OR LOWER(t.curso) = LOWER(:curso)) " +
            "AND (:anio IS NULL OR FUNCTION('YEAR', t.fechaCreacion) = :anio)")
    Page<Topico> search(String curso, Integer anio, Pageable pageable);
}
