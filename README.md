# Desafio CRUD de Clientes — Formação Desenvolvedor Moderno (DevSuperior)

API REST desenvolvida em **Java** com **Spring Boot** para gerenciamento completo (CRUD) de clientes, implementando paginação, validação de dados com Bean Validation e tratamento global de exceções customizadas.

---

## Tecnologias Utilizadas

- **Java** (LTS)
- **Spring Boot** (Web, Data JPA, Validation)
- **H2 Database** (Banco de dados em memória para testes)
- **Maven** (Gerenciador de dependências e build)

---

## Modelo de Domínio

A entidade `Client` é mapeada para a tabela `tb_client` com os seguintes atributos:

| Atributo | Tipo | Coluna no Banco | Regras de Validação |
| :--- | :--- | :--- | :--- |
| `id` | `Long` | `id` (PK, Auto Increment) | — |
| `name` | `String` | `name` | Não pode ser nulo ou vazio (`@NotBlank`) |
| `cpf` | `String` | `cpf` | — |
| `income` | `Double` | `income` | — |
| `birthDate` | `LocalDate` | `birth_date` | Não pode ser data futura (`@PastOrPresent`) |
| `children` | `Integer` | `children` | — |

---

## Como Executar o Projeto

### Pré-requisitos
- JDK instalado (Java 17 ou superior)
- Maven (ou utilizar o wrapper `./mvnw` incluso no projeto)

### Passos para execução
1. Clone o repositório:
   ```bash
   git clone https://github.com/fredericoaraujo/ds-spring_professional-desafio-03-aula-03
   ```
2. Acesse a pasta do projeto:
   ```bash
   cd ds-spring_professional-desafio-03-aula-03
   ```
3. Execute a aplicação:
   ```bash
   ./mvnw spring-boot:run
   ```
4. A API estará disponível em `http://localhost:8080`.
5. O console do banco H2 pode ser acessado em `http://localhost:8080/h2-console` (a base já inicia populada via `import.sql`).

---

## Documentação da API (Endpoints)

Base URL: `/clients`

### 1. Buscar cliente por ID
- **Requisição:** `GET /clients/{id}`
- **Respostas:**
  - `200 OK`: Retorna os dados do cliente encontrado.
  - `404 Not Found`: Quando o ID informado não existe.

### 2. Busca paginada de clientes
- **Requisição:** `GET /clients?page=0&size=6&sort=name`
- **Parâmetros de Query (opcionais):** `page`, `size`, `sort`
- **Resposta (`200 OK`):** Retorna uma página contendo a listagem ordenada de clientes.

### 3. Inserir novo cliente
- **Requisição:** `POST /clients`
- **Corpo (JSON):**
  ```json
  {
    "name": "Maria Silva",
    "cpf": "12345678901",
    "income": 6500.0,
    "birthDate": "1994-07-20",
    "children": 2
  }
  ```
- **Respostas:**
  - `201 Created`: Cliente criado com sucesso (inclui cabeçalho `Location` com a URI do novo recurso).
  - `422 Unprocessable Entity`: Dados inválidos (ex: `name` em branco ou `birthDate` futura).

### 4. Atualizar cliente
- **Requisição:** `PUT /clients/{id}`
- **Corpo (JSON):**
  ```json
  {
    "name": "Maria Silvaaa",
    "cpf": "12345678901",
    "income": 6500.0,
    "birthDate": "1994-07-20",
    "children": 2
  }
  ```
- **Respostas:**
  - `200 OK`: Cliente atualizado com sucesso.
  - `404 Not Found`: ID não encontrado.
  - `422 Unprocessable Entity`: Dados inválidos.

### 5. Deletar cliente
- **Requisição:** `DELETE /clients/{id}`
- **Respostas:**
  - `204 No Content`: Cliente removido com sucesso.
  - `404 Not Found`: ID não encontrado.

---

## Tratamento de Exceções

A aplicação utiliza `@RestControllerAdvice` para padronizar as respostas de erro:

### Exemplo de Erro `404 Not Found`
```json
{
  "timestamp": "2026-12-14T12:40:00Z",
  "status": 404,
  "message": "Client {999} not found",
  "uri": "/clients/999"
}
```

### Exemplo de Erro `422 Unprocessable Entity`
```json
{
  "timestamp": "2026-12-14T12:40:00Z",
  "status": 422,
  "message": "Dados inválidos",
  "uri": "/clients",
  "fieldErrors": [
    {
      "fieldName": "name",
      "message": "Campo requerido"
    },
    {
      "fieldName": "birthDate",
      "message": "A data de nascimento não pode ser futura"
    }
  ]
}
```

---

## Autor

Desenvolvido por **Frederico Araújo** como parte da Formação Desenvolvedor Moderno — [DevSuperior](https://devsuperior.com.br).
