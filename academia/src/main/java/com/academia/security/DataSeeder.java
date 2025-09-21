package com.academia.security;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

  private final UserAccountRepository repo;
  private final PasswordEncoder encoder;

  @Override
  public void run(String... args) {
    if (!repo.existsByUsername("admin")) {
      UserAccount u = UserAccount.builder()
          .username("admin")
          .password(encoder.encode("admin123"))
          .roles("ROLE_ADMIN,ROLE_USER")
          .build();
      repo.save(u);
    }
  }
}
