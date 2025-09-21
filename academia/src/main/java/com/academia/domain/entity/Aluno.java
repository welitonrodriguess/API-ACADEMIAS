package com.academia.domain.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Aluno {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @NotBlank private String nome;
  @Past private LocalDate dataNascimento;
  @Email @NotBlank private String email;

  @Pattern(regexp="\d{11}", message="CPF deve conter 11 dígitos numéricos")
  private String cpf;

  @Embedded
  private Endereco endereco;

  @OneToOne(mappedBy="aluno", cascade=CascadeType.ALL, orphanRemoval=true, fetch=FetchType.LAZY)
  private Matricula matricula;

  @OneToMany(mappedBy="aluno", cascade=CascadeType.ALL, orphanRemoval=true)
  private List<AvaliacaoFisica> avaliacoes = new ArrayList<>();
}
