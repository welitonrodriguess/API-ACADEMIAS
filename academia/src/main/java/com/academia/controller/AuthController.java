package com.academia.controller;

import com.academia.security.UserAccount;
import com.academia.security.UserAccountRepository;
import com.academia.security.JwtUtil;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

  private final AuthenticationManager authManager;
  private final JwtUtil jwtUtil;
  private final UserAccountRepository users;
  private final PasswordEncoder encoder;

  record LoginRequest(@NotBlank String username, @NotBlank String password) {}
  record TokenResponse(String token) {}
  record RegisterRequest(@NotBlank String username, @NotBlank String password) {}

  @PostMapping("/login")
  public ResponseEntity<TokenResponse> login(@RequestBody LoginRequest req) {
    Authentication auth = authManager.authenticate(
        new UsernamePasswordAuthenticationToken(req.username(), req.password()));
    String token = jwtUtil.generateToken(req.username());
    return ResponseEntity.ok(new TokenResponse(token));
  }

  @PostMapping("/register")
  public ResponseEntity<?> register(@RequestBody RegisterRequest req) {
    if (users.existsByUsername(req.username())) return ResponseEntity.badRequest().body("Usuário já existe");
    UserAccount u = UserAccount.builder()
        .username(req.username())
        .password(encoder.encode(req.password()))
        .roles("ROLE_USER")
        .build();
    users.save(u);
    return ResponseEntity.ok().build();
  }
}
