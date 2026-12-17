# Agendador de Notificações

API REST para agendar notificações que serão enviadas posteriormente, desenvolvida como resposta ao **Desafio Java Júnior/Pleno da Magalu**.

**Autor:** Everton Holanda Lourenço da Silva · [GitHub](https://github.com/EvertonHLS13)

## Tecnologias

- Java 21
- Spring Boot 4
- Spring Data JPA / Hibernate
- PostgreSQL
- MapStruct e Lombok
- JUnit e Mockito
- Maven, Docker e Docker Compose

## Como rodar

Pré-requisitos: Git e Docker.

```bash
git clone https://github.com/EvertonHLS13/agendamento_notificacao_api.git
cd agendamento_notificacao_api
docker compose up --build
```

A API fica disponível em `http://localhost:8080`.

## Endpoints

| Método | Rota | Descrição |
|---|---|---|
| POST | `/agendamento` | Agenda uma notificação |
| GET | `/agendamento/{id}` | Consulta uma notificação |
| DELETE | `/agendamento/{id}` | Cancela uma notificação |

### Exemplo de requisição

```bash
curl -X POST http://localhost:8080/agendamento \
  -H "Content-Type: application/json" \
  -d '{
    "emailDestinatario": "email@exemplo.com",
    "telefoneDestinatario": "11999999999",
    "mensagem": "Favor retornar à loja com urgência",
    "dataHoraEnvio": "01-01-2099 10:30:00"
  }'
```

As datas usam o formato `dd-MM-yyyy HH:mm:ss`.

## Testes

Com JDK 21 e Maven instalados:

```bash
mvn test
```
