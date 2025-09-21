package com.academia.service;

import com.academia.domain.entity.Matricula;
import com.academia.repository.MatriculaRepository;
import com.academia.repository.AlunoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service @RequiredArgsConstructor
public class MatriculaService {
  private final MatriculaRepository matriculas;
  private final AlunoRepository alunos;

  public Matricula create(Long alunoId) {
    var aluno = alunos.findById(alunoId).orElseThrow();
    if (matriculas.existsByAlunoId(alunoId)) throw new IllegalStateException("Aluno já possui matrícula");
    var m = Matricula.builder().aluno(aluno)
        .dataInicio(java.time.LocalDate.now())
        .status(Matricula.StatusMatricula.ATIVA).build();
    return matriculas.save(m);
  }
}
