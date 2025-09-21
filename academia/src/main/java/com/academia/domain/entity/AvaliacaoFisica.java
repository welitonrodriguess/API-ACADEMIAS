package com.academia.domain.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class AvaliacaoFisica {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Positive private Double peso;   // kg
  @Positive private Double altura; // m

  private LocalDateTime criadaEm;

  @ManyToOne(fetch=FetchType.LAZY)
  @JoinColumn(name="aluno_id", nullable=false)
  private Aluno aluno;

  @PrePersist
  void pre() { if (criadaEm == null) criadaEm = LocalDateTime.now(); }

  @Transient
  public Double getImc() { return (altura != null && altura > 0) ? peso / (altura * altura) : null; }
}
