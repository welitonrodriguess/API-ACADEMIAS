package com.academia.repository;

import com.academia.domain.entity.Matricula;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MatriculaRepository extends JpaRepository<Matricula, Long> {
  boolean existsByAlunoId(Long alunoId);
}
