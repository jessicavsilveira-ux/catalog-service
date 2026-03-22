# CatalogService

Catálogo de produtos desenvolvido como projeto de aprendizado em Spring Boot, com persistência em memória (H2) e integração com Spring Data JPA.

## Descrição

Este serviço permite gerenciar produtos, permitindo criar e listar produtos via API REST. É uma aplicação de exemplo para estudos de microserviços e Spring Boot.

### Funcionalidades

- Listar todos os produtos (`GET /produtos`)  
- Criar novo produto (`POST /produtos`)  
- Endpoint raiz (`/`) com mensagem de status do serviço  

## Tecnologias Utilizadas

- Java 17  
- Spring Boot 3  
- Spring Web  
- Spring Data JPA  
- H2 Database (em memória)  
- Maven  

## Endpoints

### Raiz


GET /


Resposta:

Catálogo de produtos disponível! Use /produtos para acessar os produtos.


### Listar Produtos


GET /produtos


Retorna uma lista de produtos cadastrados. Inicialmente retorna uma lista vazia `[]`.

Exemplo de resposta:
```json
[]

Criar Produto
POST /produtos
Content-Type: application/json

Exemplo de corpo da requisição:

{
  "nome": "Caneta",
  "preco": 3.50
}

Exemplo de resposta:

{
  "id": 1,
  "nome": "Caneta",
  "preco": 3.50
}
Como Rodar
Clone o repositório:
git clone <URL_DO_REPOSITORIO>
Entre na pasta do projeto:
cd catalogservice
Execute o projeto com Maven:
./mvnw spring-boot:run

O serviço ficará disponível em http://localhost:8080.

Testando a API

Exemplo de requisição para criar produto (usando PowerShell):

Invoke-RestMethod -Uri http://localhost:8080/produtos -Method Post -Body '{"nome": "Caneta", "preco": 3.50}' -ContentType "application/json"

Exemplo de requisição para listar produtos:

Invoke-RestMethod -Uri http://localhost:8080/produtos -Method Get
Estrutura do Projeto
src/main/java/com/dio/catalogservice
├── CatalogserviceApplication.java
├── Produto.java
├── ProdutoController.java
└── ProdutoRepository.java
Produto → entidade JPA representando o produto
ProdutoController → endpoints REST
ProdutoRepository → interface JPA para persistência
Observações
O banco H2 é em memória, portanto os dados são apagados ao reiniciar a aplicação.
Spring Cloud Eureka foi configurado, mas não é obrigatório para o funcionamento básico do serviço.

Autora: Jéssica Silveira