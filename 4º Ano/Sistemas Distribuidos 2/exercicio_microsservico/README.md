# Microsserviço de Produtos

Exemplo de microsserviço REST construído com Java 17, Spring Boot e PostgreSQL. A API permite criar, consultar, atualizar e remover produtos.

## Requisitos

- JDK 17
- Maven 3.9 ou superior
- Docker e Docker Compose (para iniciar o PostgreSQL)

## Executar

Na pasta do projeto, inicie a base de dados:

```bash
docker compose up -d
```

Inicie a aplicação:

```bash
mvn spring-boot:run
```

A API ficará disponível em `http://localhost:8080/api/produtos`. As credenciais e o endereço da base podem ser alterados com `DB_URL`, `DB_USERNAME` e `DB_PASSWORD`. Por padrão, o Hibernate cria/atualiza a tabela `produtos` ao iniciar a aplicação; esse comportamento é apenas para demonstração.

## Endpoints

| Método | Caminho | Descrição | Resposta |
|---|---|---|---|
| `GET` | `/api/produtos` | Lista os produtos | `200 OK` |
| `GET` | `/api/produtos/{id}` | Consulta um produto | `200 OK` ou `404 Not Found` |
| `POST` | `/api/produtos` | Cria um produto | `201 Created` |
| `PUT` | `/api/produtos/{id}` | Atualiza um produto | `200 OK` ou `404 Not Found` |
| `DELETE` | `/api/produtos/{id}` | Remove um produto | `204 No Content` ou `404 Not Found` |

Exemplo para criar um produto:

```bash
curl -i -X POST http://localhost:8080/api/produtos \
  -H 'Content-Type: application/json' \
  -d '{"nome":"Teclado","descricao":"Teclado mecânico","preco":25.50,"stock":10}'
```

O preço deve ser maior que zero, o stock não pode ser negativo e o nome é obrigatório. Os erros de validação e os produtos inexistentes são devolvidos em formato `application/problem+json`.

## Testes

```bash
mvn test
```
