package com.academia.controller;

import com.academia.domain.dto.AvaliacaoCreateDTO;
import com.academia.domain.entity.AvaliacaoFisica;
import com.academia.service.AvaliacaoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/avaliacoes")
@RequiredArgsConstructor
public class AvaliacaoController {
  private final AvaliacaoService service;

  @PostMapping
  public ResponseEntity<AvaliacaoFisica> create(@Valid @RequestBody AvaliacaoCreateDTO dto) {
    return ResponseEntity.status(201).body(
      service.create(dto.alunoId(), dto.peso(), dto.altura())
    );
  }

  @GetMapping("/aluno/{alunoId}")
  public List<AvaliacaoFisica> listByAluno(@PathVariable Long alunoId) {
    return service.byAluno(alunoId);
  }
}
