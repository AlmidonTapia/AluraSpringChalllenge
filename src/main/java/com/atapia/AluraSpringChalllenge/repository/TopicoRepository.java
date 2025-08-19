package com.atapia.AluraSpringChalllenge.repository;

import com.atapia.AluraSpringChalllenge.entity.Topico;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface TopicoRepository extends JpaRepository<Topico, Long> {

    @Query("SELECT t FROM Topico t WHERE t.curso.nombre = :curso AND YEAR(t.fechaCreacion) = :ano")
    Page<Topico> findByCursoAndAno(String curso, Integer ano, Pageable pageable);

    Boolean existsByTituloAndMensaje(String titulo, String mensaje);
}
