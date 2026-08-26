# SmartBudget Voice1 API

Backend funcional de estudo com Java 23, Spring Boot 3.5x, Spring AI 1.1.8, SQLite, JWT, Swagger, MapStruct, Lombok, JUnit 5 e Mockito.

## Rodar
```bash
cd backend
mvn clean test
mvn spring-boot:run
```

API: http://localhost:8080  
Swagger: http://localhost:8080/swagger-ui.html

## Fluxo de teste
1. POST `/api/auth/register`
2. POST `/api/auth/login`
3. Copie o token JWT.
4. Use `Authorization: Bearer TOKEN` nos endpoints protegidos.
5. Crie categoria em `/api/categories`.
6. Cadastre transação em `/api/transactions`.
7. Consulte `/api/dashboard`.
8. Teste `/api/ai/interpret` com `{"text":"Gastei 80 reais no supermercado."}`.

## IA
Sem chave, o interpretador local funciona para demonstração. Para ativar Spring AI:
- `OPENAI_API_KEY=sua-chave`
- `AI_ENABLED=true`
- `SPRING_AI_TRANSCRIPTION_MODEL=openai`

O Speech-to-Text usa a API de transcrição do Spring AI/OpenAI.
