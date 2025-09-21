package com.academia.domain.dto;

import jakarta.validation.constraints.*;

public record AvaliacaoCreateDTO(
  @Positive Double peso,
  @Positive Double altura,
  @Positive Long alunoId
) {}
