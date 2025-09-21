package com.academia;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Map;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class AuthAndApiFlowTest {

  @Autowired MockMvc mvc;
  @Autowired ObjectMapper om;

  @Test
  void fullFlow() throws Exception {
    // register
    mvc.perform(post("/auth/register")
        .contentType(MediaType.APPLICATION_JSON)
        .content(om.writeValueAsString(Map.of("username","user","password","123456"))))
        .andExpect(status().isOk());

    // login
    String token = mvc.perform(post("/auth/login")
        .contentType(MediaType.APPLICATION_JSON)
        .content(om.writeValueAsString(Map.of("username","user","password","123456"))))
        .andExpect(status().isOk())
        .andReturn().getResponse().getContentAsString();
    String jwt = om.readTree(token).get("token").asText();

    // create aluno
    var aluno = Map.of(
        "nome", "João da Silva",
        "dataNascimento", LocalDate.of(1990,1,1).toString(),
        "email", "joao@example.com",
        "cpf", "12345678901",
        "endereco", Map.of("logradouro","Rua A","numero","10","bairro","Centro","cidade","JS","uf","SC","cep","89250000")
    );
    mvc.perform(post("/api/alunos")
        .header("Authorization", "Bearer " + jwt)
        .contentType(MediaType.APPLICATION_JSON)
        .content(om.writeValueAsString(aluno)))
        .andExpect(status().isCreated());

    // list alunos
    mvc.perform(get("/api/alunos")
        .header("Authorization", "Bearer " + jwt))
        .andExpect(status().isOk());
  }

  @Test
  void unauthorizedWhenNoToken() throws Exception {
    mvc.perform(get("/api/alunos")).andExpect(status().isUnauthorized());
  }
}
