# Estoque

API REST de exemplo para controle de estoque de alimentos. Permite cadastrar alimentos e consultar os itens armazenados, incluindo nome, quantidade e data de validade. A aplicação usa H2 em memória: os dados são apagados ao encerrar o processo.

## Tecnologias

- Java 17
- Spring Boot 4.1.0, Spring Web MVC e Spring Data JPA / Hibernate
- H2 em memória
- Maven Wrapper
- JUnit 5 e testes do Spring Boot

## Arquitetura

```text
controller/  -> endpoints HTTP
service/     -> operações da aplicação
repository/  -> acesso aos dados com Spring Data JPA
model/       -> entidade persistida
```

O `FoodController` delega as operações ao `FoodService`, que usa `FoodRepository` para consultar ou persistir `Food` na tabela `food_table`.

## Modelo de dados

| Campo | Tipo | Descrição |
| --- | --- | --- |
| `id` | `Long` | Identificador gerado automaticamente |
| `name` | `String` | Nome do alimento |
| `quantity` | `Integer` | Quantidade disponível |
| `expirationDate` | `LocalDate` | Validade no formato `AAAA-MM-DD` |

## Executar

Requisito: JDK 17 ou superior. O Maven Wrapper já está incluído.

Linux/macOS:

```bash
./mvnw spring-boot:run
```

Windows:

```bat
mvnw.cmd spring-boot:run
```

A API fica disponível em `http://localhost:8080`.

## Endpoints

| Método | Rota | Ação |
| --- | --- | --- |
| `GET` | `/food` | Lista os alimentos cadastrados |
| `POST` | `/food` | Cadastra um alimento |

Exemplo de cadastro:

```bash
curl -X POST http://localhost:8080/food \
  -H "Content-Type: application/json" \
  -d '{"name":"Arroz","quantity":10,"expirationDate":"2027-01-31"}'
```

Resposta esperada:

```json
{
  "id": 1,
  "name": "Arroz",
  "quantity": 10,
  "expirationDate": "2027-01-31"
}
```

## H2 e testes

Com a aplicação em execução, o console H2 está em `http://localhost:8080/h2-console`:

| Propriedade | Valor |
| --- | --- |
| JDBC URL | `jdbc:h2:mem:testdb` |
| Usuário | `castro` |
| Senha | *(vazia)* |
| Driver | `org.h2.Driver` |

Execute os testes com:

```bash
./mvnw test
```

Este projeto é uma base simples para desenvolvimento local; não oferece persistência entre reinicializações nem deve ser usado como configuração de produção sem adaptações.