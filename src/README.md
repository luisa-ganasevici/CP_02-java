# CRUD de Brinquedos - Spring Boot + Oracle

## Descrição do Projeto

Projeto desenvolvido em Java utilizando Spring Boot, Maven e Oracle SQL Developer com o objetivo de implementar um sistema CRUD (Create, Read, Update e Delete) para gerenciamento de brinquedos destinados a crianças de até 14 anos.

O sistema realiza integração entre:

* Postman
* Aplicação Spring Boot
* Banco de Dados Oracle SQL Developer

Fluxo da aplicação:

```text
Postman -> Programa Spring Boot -> Banco Oracle
```

# Tecnologias Utilizadas

* Java 21
* Spring Boot
* Maven
* Oracle SQL Developer
* Postman
* JPA / Hibernate

# Dependências Utilizadas

* spring-boot-starter-data-jpa
* spring-boot-starter-webmvc
* spring-boot-devtools
* ojdbc11

# Configuração do Banco de Dados

Arquivo `application.properties`:

```properties
spring.application.name=brinquedos

spring.datasource.url=jdbc:oracle:thin:@//oracle.fiap.com.br:1521/orcl

spring.datasource.username=rm563403
spring.datasource.password=230107
spring.datasource.driver-class-name=oracle.jdbc.OracleDriver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

# Banco de Dados

Tabela utilizada no Oracle SQL Developer:

```text
TDS_TB_BRINQUEDOS
```

Campos utilizados:

* ID
* NOME
* TIPO
* TAMANHO
* CLASSIFICACAO
* PRECO

# Organização do Projeto

O projeto foi dividido em:

* Controller → responsável pelos endpoints
* Model → responsável pela entidade Brinquedo
* Repository → responsável pela comunicação com o banco
* Application → inicialização do Spring Boot

# Endpoints CRUD

## CREATE - POST

Endpoint:

```text
http://localhost:8080/brinquedos
```

Exemplo JSON:

```json
{
  "nome": "Barbie",
  "tipo": "Boneca",
  "tamanho": "M",
  "classificacao": "+6 anos",
  "preco": 100
}
```

## READ - GET

Listar todos os brinquedos:

```text
http://localhost:8080/brinquedos
```

Buscar brinquedo por ID:

```text
http://localhost:8080/brinquedos/1
```

## UPDATE - PUT

Endpoint:

```text
http://localhost:8080/brinquedos/1
```

Exemplo JSON:

```json
{
  "nome": "Nintendo Switch",
  "tipo": "Videogame",
  "tamanho": "M",
  "classificacao": "+10 anos",
  "preco": 1200
}
```

## DELETE - DELETE

Endpoint:

```text
http://localhost:8080/brinquedos/2
```

Realiza a exclusão do brinquedo pelo ID.

# Funcionamento do Sistema

O sistema utiliza Spring Boot com JPA/Hibernate para realizar a comunicação entre a aplicação e o banco Oracle.

Todos os testes foram realizados utilizando o Postman com integração completa ao Oracle SQL Developer.

# Exemplo de Retorno GET

```json
[
  {
    "id": 1,
    "nome": "Nintendo Switch",
    "tipo": "Videogame",
    "tamanho": "M",
    "classificacao": "+10 anos",
    "preco": 1200.0
  },
  {
    "id": 3,
    "nome": "Barbie",
    "tipo": "Boneca",
    "tamanho": "M",
    "classificacao": "+6 anos",
    "preco": 100.0
  }
]
```


# Integrantes

RM 563403 Luísa Ganasevici de Abreu

RM 561190 Ana Claudia Fernandes Martins 