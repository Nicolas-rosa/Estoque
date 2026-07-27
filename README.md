# Estoque

API REST simples para controle de estoque de alimentos. O projeto permite cadastrar alimentos e consultar todos os itens armazenados, mantendo nome, quantidade e data de validade.

## Tecnologias

- Java 17
- Spring Boot 4.1.0
- Spring Web MVC
- Spring Data JPA / Hibernate
- Banco de dados H2 em memória
- Maven (inclui Maven Wrapper)
- JUnit 5 e testes do Spring Boot

## Arquitetura

O código está organizado em camadas:

```text
controller/  -> expõe os endpoints HTTP
service/     -> concentra as operações da aplicação
repository/  -> acesso aos dados com Spring Data JPA
model/       -> entidade persistida no banco
```

A requisição chega ao `FoodController`, que delega a regra ao `FoodService`. O serviço usa `FoodRepository` para persistir ou buscar a entidade `Food`.

## Modelo de dados

A entidade `Food` é armazenada na tabela `food_table`.

| Campo | Tipo | Descrição |
| --- | --- | --- |
| `id` | `Long` | Identificador gerado automaticamente. |
| `name` | `String` | Nome do alimento. |
| `quantity` | `Integer` | Quantidade disponível em estoque. |
| `expirationDate` | `LocalDate` | Data de validade, no formato `AAAA-MM-DD`. |

## Pré-requisitos

- JDK 17 ou superior
- Não é necessário instalar o Maven: o projeto contém o Maven Wrapper (`mvnw` e `mvnw.cmd`).

## Como executar

No Linux ou macOS:

```bash
./mvnw spring-boot:run
```

No Windows:

```bat
mvnw.cmd spring-boot:run
```

Por padrão, a API fica disponível em `http://localhost:8080`.

Para gerar o pacote executável:

```bash
./mvnw clean package
java -jar target/Estoque-0.0.1-SNAPSHOT.jar
```

## Endpoints

| Método | Rota | Descrição |
| --- | --- | --- |
| `GET` | `/food` | Lista todos os alimentos cadastrados. |
| `POST` | `/food` | Cadastra um novo alimento. |

### Listar alimentos

```http
GET /food
```

Resposta de exemplo:

```json
[
  {
    "id": 1,
    "name": "Arroz",
    "quantity": 10,
    "expirationDate": "2027-01-31"
  }
]
```

### Cadastrar alimento

```http
POST /food
Content-Type: application/json
```

```json
{
  "name": "Arroz",
  "quantity": 10,
  "expirationDate": "2027-01-31"
}
```

Exemplo com `curl`:

```bash
curl -X POST http://localhost:8080/food \
  -H "Content-Type: application/json" \
  -d '{"name":"Arroz","quantity":10,"expirationDate":"2027-01-31"}'
```

## Banco de dados H2

O projeto usa o banco H2 em memória, configurado em `src/main/resources/application.yml` com a URL `jdbc:h2:mem:testdb`. Portanto, os dados são descartados quando a aplicação é encerrada.

Com a aplicação em execução, o console pode ser acessado em:

```text
http://localhost:8080/h2-console
```

Use os dados abaixo para conectar:

| Propriedade | Valor |
| --- | --- |
| JDBC URL | `jdbc:h2:mem:testdb` |
| Usuário | `castro` |
| Senha | *(vazia)* |
| Driver | `org.h2.Driver` |

## Testes

Execute os testes com:

```bash
./mvnw test
```

Atualmente há um teste de contexto (`EstoqueApplicationTests`), que verifica se a aplicação Spring consegue iniciar.

## Próximos aprimoramentos

- Expor endpoints para buscar, atualizar e remover alimentos (a operação de remoção já existe na camada de serviço).
- Adicionar validações para nome, quantidade e data de validade.
- Implementar tratamento padronizado de erros HTTP.
- Criar testes de integração para os endpoints.
- Trocar o H2 por um banco persistente, como PostgreSQL, em ambiente de produção.

