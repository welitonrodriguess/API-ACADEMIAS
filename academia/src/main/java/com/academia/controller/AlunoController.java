package com.academia.controller;

import com.academia.domain.dto.AlunoCreateDTO;
import com.academia.domain.entity.Aluno;
import com.academia.service.AlunoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alunos")
@RequiredArgsConstructor
public class AlunoController {
  private final AlunoService service;

  @PostMapping
  public ResponseEntity<Aluno> create(@Valid @RequestBody AlunoCreateDTO dto) {
    var aluno = Aluno.builder()
        .nome(dto.nome()).dataNascimento(dto.dataNascimento())
        .email(dto.email()).cpf(dto.cpf()).endereco(dto.endereco())
        .build();
    return ResponseEntity.status(201).body(service.create(aluno));
  }

  @GetMapping
  public List<Aluno> list(@RequestParam(required=false) String nome) {
    return service.list(nome);
  }

  @GetMapping("/page")
  public Page<Aluno> page(Pageable pageable) {
    return service.page(pageable);
  }

  @GetMapping("/{id}")
  public Aluno get(@PathVariable Long id) { return service.get(id); }

  @DeleteMapping("/{id}")
  public void delete(@PathVariable Long id) { service.delete(id); }
}
