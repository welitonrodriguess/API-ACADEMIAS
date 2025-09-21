# Academia API (Full Pump)

API REST para gestão de **Academia de Ginástica** com **Spring Boot 3**, **Spring Data JPA**, **Security + JWT**, **H2** e **tests**.

## Como rodar
```bash
mvn spring-boot:run
```
- Console H2: `http://localhost:8080/h2` (user: `sa`, sem senha)
- Usuário seedado: `admin / admin123`

## Autenticação
1. **Registrar**: `POST /auth/register` body:
```json
{ "username": "user", "password": "123456" }
```
2. **Login**: `POST /auth/login` body:
```json
{ "username": "user", "password": "123456" }
```
Retorna `{ "token": "..." }`.

3. Use o token: header `Authorization: Bearer <token>` nas rotas `/api/**`.

## Endpoints principais
- `POST /api/alunos`
- `GET /api/alunos`
- `GET /api/alunos/page?page=0&size=10`
- `GET /api/alunos/{id}`
- `DELETE /api/alunos/{id}`
- `POST /api/matriculas`
- `POST /api/avaliacoes`
- `GET /api/avaliacoes/aluno/{alunoId}`
