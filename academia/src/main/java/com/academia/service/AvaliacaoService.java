package com.academia.service;

import com.academia.domain.entity.AvaliacaoFisica;
import com.academia.repository.AvaliacaoFisicaRepository;
import com.academia.repository.AlunoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service @RequiredArgsConstructor
public class AvaliacaoService {
  private final AvaliacaoFisicaRepository avals;
  private final AlunoRepository alunos;

  public AvaliacaoFisica create(Long alunoId, Double peso, Double altura) {
    var aluno = alunos.findById(alunoId).orElseThrow();
    var av = AvaliacaoFisica.builder().aluno(aluno).peso(peso).altura(altura).build();
    return avals.save(av);
  }

  public List<AvaliacaoFisica> byAluno(Long alunoId) { return avals.findByAlunoId(alunoId); }
}
