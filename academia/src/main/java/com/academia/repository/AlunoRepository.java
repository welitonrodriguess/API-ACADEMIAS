package com.academia.repository;

import com.academia.domain.entity.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

import java.util.List;

public interface AlunoRepository extends JpaRepository<Aluno, Long>, PagingAndSortingRepository<Aluno, Long> {
  List<Aluno> findByNomeContainingIgnoreCase(String nome);
  boolean existsByEmail(String email);
}
