# Desafio: Filmes Favoritos (POST)

Este projeto é uma API RESTful desenvolvida em Spring Boot que permite a criação e validação de dados de filmes favoritos, simulando o comportamento de sistemas reais como o IMDb e o catálogo do Fiscalizei.

## Objetivo
Implementar um endpoint `POST` utilizando `@PostMapping` e `@RequestBody` para receber, validar e registrar um novo filme no sistema.

## 🛠️ Tecnologias Utilizadas
* **Java 17**
* **Spring Boot 3.x**
* **Maven**

## 🚀 Como Executar
1. Clone o repositório ou baixe o código-fonte.
2. Execute a aplicação pela sua IDE ou usando o comando no terminal:
   `./mvnw spring-boot:run`
3. A API estará rodando em `http://localhost:8080`.

## 🧪 Como Testar no Postman / Thunder Client
Para testar a criação de filmes, utilize uma ferramenta de requisições HTTP configurando o método para **POST** na URL:
`http://localhost:8080/api/v1/filmes`

### ✅ Teste de Sucesso (Status 201 - Created)
Envie o seguinte JSON válido no corpo (Body) da requisição:

```json
{
  "titulo": "Matrix",
  "ano": 1999,
  "genero": "Ficção"
}
Resultado esperado: A API retornará o status 201 Created e exibirá os dados do filme criado no corpo da resposta.

## Teste de Validação (Status 400 - Bad Request)
Para testar a validação de segurança, envie um JSON com o campo titulo vazio ou nulo:
{
  "titulo": "",
  "ano": 2026,
  "genero": "Ação"
}
