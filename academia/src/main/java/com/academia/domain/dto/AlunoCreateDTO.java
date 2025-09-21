package com.academia.domain.dto;

import com.academia.domain.entity.Endereco;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record AlunoCreateDTO(
  @NotBlank String nome,
  @Past LocalDate dataNascimento,
  @Email @NotBlank String email,
  @Pattern(regexp="\d{11}") String cpf,
  Endereco endereco
) {}
