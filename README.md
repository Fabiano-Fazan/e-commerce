# E-commerce

Projeto de estudo para aprender Java, Spring Boot, PostgreSQL, Flyway, threads
e programação assíncrona. Começa como **monolito modular** e será migrado
para **microsserviços**.

## Tecnologias

- Java 25
- Spring Boot 4.2.0 (Web MVC, Data JPA, Validation, Security)
- PostgreSQL 16
- Flyway (migrations)
- Testcontainers e MockMvc (testes de integração)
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

A segurança ainda usa a configuração padrão do Spring Security: o usuário é
`user` e a senha é gerada no console a cada inicialização.

## Como rodar os testes

Os testes usam Testcontainers, então o Docker precisa estar aberto.

```
./mvnw test
```

## Estrutura

O código é organizado por **domínio**, não por camada técnica:

```
com.projetos.e_commerce
├── catalog        # tratamento de erros do catálogo
│   ├── category   # categorias
│   └── product    # produtos
└── inventory      # saldo e movimentações de estoque (em construção)
```

## API

| Método | Caminho | Ação |
|---|---|---|
| `POST` | `/v1/categories` | Cria categoria |
| `GET` | `/v1/categories` | Lista categorias |
| `GET` | `/v1/categories/{id}` | Busca categoria |
| `PUT` | `/v1/categories/{id}` | Atualiza categoria |
| `DELETE` | `/v1/categories/{id}` | Remove categoria sem produtos |
| `POST` | `/v1/products` | Cria produto |
| `GET` | `/v1/products` | Lista produtos |
| `GET` | `/v1/products/{id}` | Busca produto |
| `GET` | `/v1/products/category/{categoryId}` | Lista produtos da categoria |
| `PUT` | `/v1/products/{id}` | Atualiza produto |
| `DELETE` | `/v1/products/{id}` | Remove produto |

## Roadmap

### 1. Catálogo

- [x] Persistência de `Category` e `Product` com Flyway e testes
- [x] API REST (DTOs, validação, service, controller)
- [x] Tratamento global de erros (400, 404, 409 e 500)
- [x] Testes dos erros com MockMvc
- [ ] Testes dos cenários de sucesso da API
- [ ] Logs dos erros 4xx como `warn`, sem stack trace

### 2. Estoque (em andamento)

- [x] Entidades `Stock` e `StockMovement`
- [x] Migration `V3` com as tabelas de estoque
- [ ] Ajustar restrições: quantidades válidas e preços obrigatórios iguais no banco e nas entidades
- [ ] Remover `quantity` de `Product` (o saldo pertence ao `Stock`)
- [ ] Repositories e service, gravando saldo e movimentação na mesma transação
- [ ] API REST do estoque e erro 409 para saldo insuficiente
- [ ] Testes do estoque

### 3. Clientes e pedidos

- [ ] Cadastro de clientes
- [ ] Pedidos com baixa de estoque na mesma transação

### 4. Concorrência e assíncrono

- [ ] Lock otimista (`@Version`) e pessimista no estoque
- [ ] `@Async`, `CompletableFuture`, `ExecutorService` e Virtual Threads

### 5. Segurança

- [ ] Autenticação com JWT
- [ ] Liberar o Swagger

### 6. Microsserviços

- [ ] Separar os módulos em serviços
- [ ] Mensageria (Kafka ou RabbitMQ)
- [ ] API Gateway
