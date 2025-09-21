package com.academia.security;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
public class JpaUserDetailsService implements UserDetailsService {
  private final UserAccountRepository repo;

  @Override
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    UserAccount u = repo.findByUsername(username)
        .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado"));
    List<GrantedAuthority> auths = Arrays.stream(u.getRoles().split(","))
        .map(String::trim).filter(s->!s.isBlank()).map(SimpleGrantedAuthority::new).toList();
    return User.builder().username(u.getUsername()).password(u.getPassword()).authorities(auths).build();
  }
}
