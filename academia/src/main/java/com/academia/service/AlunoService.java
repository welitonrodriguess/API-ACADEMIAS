package com.academia.service;

import com.academia.domain.entity.Aluno;
import com.academia.repository.AlunoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service @RequiredArgsConstructor
public class AlunoService {
  private final AlunoRepository repo;

  public Aluno create(Aluno a) {
    if (repo.existsByEmail(a.getEmail())) throw new IllegalArgumentException("E-mail já cadastrado");
    return repo.save(a);
  }
  public List<Aluno> list(String nome) {
    return (nome == null || nome.isBlank()) ? repo.findAll() : repo.findByNomeContainingIgnoreCase(nome);
  }
  public Page<Aluno> page(Pageable pageable) { return repo.findAll(pageable); }
  public Aluno get(Long id) { return repo.findById(id).orElseThrow(); }
  public void delete(Long id) { repo.deleteById(id); }
}
