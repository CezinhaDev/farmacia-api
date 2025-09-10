# Farmácia API

API RESTful para gerenciamento de medicamentos em uma farmácia, desenvolvida em **Spring Boot** com **Java 17** e **PostgreSQL**.

---

## Sumário

- [Funcionalidades](#funcionalidades)  
- [Tecnologias](#tecnologias)  
- [Requisitos](#requisitos)  
- [Configuração do Projeto](#configuração-do-projeto)  
- [Endpoints](#endpoints)  
- [Exemplos de JSON](#exemplos-de-json)  
- [Execução](#execução)  
- [Licença](#licença)  

---

## Funcionalidades

- Listar todos os remédios cadastrados.  
- Buscar remédio por ID.  
- Criar um novo remédio.  
- Atualizar um remédio existente.  
- Tratamento de exceções para recursos não encontrados.  

---

## Tecnologias

- Java 17  
- Spring Boot 3.5.5  
- Spring Data JPA  
- Spring Web  
- Spring Validation  
- PostgreSQL  
- Maven  

---

## Requisitos

- Java 17 ou superior  
- Maven 3.8+  
- PostgreSQL  

---

## Configuração do Projeto

1. Clone o repositório:

git clone <url-do-repositorio>
Configure o banco de dados PostgreSQL no application.properties:

properties
Copiar código
spring.datasource.url=jdbc:postgresql://localhost:5432/farmacia
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
O Hibernate criará automaticamente a tabela remedios.

Endpoints
Método	Endpoint	Descrição
GET	/listar	Lista todos os remédios
GET	/{id}	Busca remédio por ID
POST	/salvar	Cria um novo remédio
PUT	/{id}	Atualiza remédio existente

Exemplos de JSON
Criar um remédio (POST /salvar)

{
  "nome": "Paracetamol",
  "descricao": "Analgesico e antitérmico",
  "preco": 12.50,
  "quantidade": 50,
  "validade": "2025-12-31"
}
Atualizar um remédio (PUT /{id})

{
  "nome": "Ibuprofeno",
  "descricao": "Anti-inflamatório",
  "preco": 15.00,
  "quantidade": 100,
  "validade": "2026-06-30"
}
Resposta de listar todos os remédios (GET /listar)

[
  {
    "id": 1,
    "nome": "Paracetamol",
    "descricao": "Analgesico e antitérmico",
    "preco": 12.50,
    "quantidade": 50,
    "validade": "2025-12-31"
  },
  {
    "id": 2,
    "nome": "Ibuprofeno",
    "descricao": "Anti-inflamatório",
    "preco": 15.00,
    "quantidade": 100,
    "validade": "2026-06-30"
  }
]
Resposta de buscar remédio por ID (GET /{id})

{
  "id": 1,
  "nome": "Paracetamol",
  "descricao": "Analgesico e antitérmico",
  "preco": 12.50,
  "quantidade": 50,
  "validade": "2025-12-31"
}
Execução
Para rodar o projeto:


mvn spring-boot:run
A API estará disponível em: http://localhost:8080/

Licença
Este projeto está licenciado sob a licença MIT.