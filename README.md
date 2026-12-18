# E-commerce

Projeto de estudo para aprender Java, Spring Boot, PostgreSQL, Flyway, threads
e programação assíncrona. Começa como **monolito modular** e será migrado
para **microsserviços**.

## Tecnologias

- Java 25
- Spring Boot 4.2.0 (Web MVC, Data JPA, Validation, Security)
- PostgreSQL 16
- Flyway (migrations)
- Testcontainers (testes de integração)
- Maven

## Pré-requisitos

- JDK 25
- Docker Desktop em execução

## Como rodar

O Spring Boot sobe o PostgreSQL sozinho a partir do `compose.yaml`.

```
./mvnw spring-boot:run
```

As migrations do Flyway são aplicadas automaticamente na inicialização.

## Como rodar os testes

Os testes usam Testcontainers, então o Docker precisa estar aberto.

```
./mvnw test
```

## Estrutura

O código é organizado por **domínio**, não por camada técnica:

```
com.projetos.e_commerce
└── catalog      # categorias e produtos
```

## Roadmap

- [x] Persistência do catálogo (Category e Product) com Flyway e testes
- [ ] API REST do catálogo (DTOs, validação, service, controller)
- [ ] Clientes, pedidos e estoque (transações)
- [ ] Concorrência e processamento assíncrono
- [ ] Autenticação com JWT
- [ ] Migração para microsserviços