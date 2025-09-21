package com.academia.controller;

import com.academia.domain.dto.MatriculaCreateDTO;
import com.academia.domain.entity.Matricula;
import com.academia.service.MatriculaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/matriculas")
@RequiredArgsConstructor
public class MatriculaController {
  private final MatriculaService service;

  @PostMapping
  public ResponseEntity<Matricula> create(@Valid @RequestBody MatriculaCreateDTO dto) {
    return ResponseEntity.status(201).body(service.create(dto.alunoId()));
  }
}
