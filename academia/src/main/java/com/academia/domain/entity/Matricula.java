package com.academia.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Matricula {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private LocalDate dataInicio;

  @Enumerated(EnumType.STRING)
  private StatusMatricula status;

  @OneToOne
  @JoinColumn(name="aluno_id", nullable=false, unique=true)
  private Aluno aluno;

  public enum StatusMatricula { ATIVA, INATIVA, TRANCADA }
}
