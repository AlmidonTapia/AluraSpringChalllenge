package com.atapia.AluraSpringChalllenge.repository;

import com.atapia.AluraSpringChalllenge.entity.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CursoRepository extends JpaRepository<Curso, Long> {
}
