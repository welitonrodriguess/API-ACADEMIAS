package com.academia.security;

import jakarta.persistence.*;
import lombok.*;

@Entity @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class UserAccount {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(unique = true, nullable = false)
  private String username;

  @Column(nullable = false)
  private String password; // encoded

  // Roles separados por vírgula, ex: "ROLE_ADMIN,ROLE_USER"
  @Column(nullable = false)
  private String roles;
}
