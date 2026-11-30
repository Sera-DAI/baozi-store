# Baozi Store – API REST

Trabalho de **Desenvolvimento Web Back-End** (UNINTER). API REST simples para controlar clientes, produtos e pedidos da Baozi Store, uma loja de pão chinês.

**Tecnologias:** Java 21, Spring Boot 3.4, Spring Data JPA, banco H2 em arquivo (com perfil MySQL opcional), JSON, Postman.

## Estrutura (MVC)

```
src/main/java/br/com/baozistore
├── model/        Cliente, Produto, Pedido (entidades JPA)
├── repository/   ClienteRepository, ProdutoRepository, PedidoRepository
├── controller/   ClienteController, ProdutoController, PedidoController
├── dto/          PedidoRequest
└── exception/    RecursoNaoEncontradoException, TratadorDeErros
```

## Como executar

```bash
./mvnw spring-boot:run        # Windows: mvnw.cmd spring-boot:run
```

- API: http://localhost:8080
- Console H2: http://localhost:8080/h2-console (JDBC URL `jdbc:h2:file:./data/baozistore`, usuário `sa`, senha vazia)
- MySQL (opcional): `./mvnw spring-boot:run -Dspring-boot.run.profiles=mysql` (ajuste usuário e senha em `application-mysql.properties`)

## Endpoints

| Método | Clientes | Produtos | Pedidos |
|---|---|---|---|
| POST (criar) | `/clientes` | `/produtos` | `/pedidos` |
| GET (listar todos) | `/clientes` | `/produtos` | `/pedidos` |
| GET (por ID) | `/clientes/{id}` | `/produtos/{id}` | `/pedidos/{id}` |
| PUT (atualizar, opcional) | `/clientes/{id}` | `/produtos/{id}` | `/pedidos/{id}` |
| DELETE (apagar) | `/clientes/{id}` | `/produtos/{id}` | `/pedidos/{id}` |

Exemplos de corpo JSON:

```json
POST /clientes  { "nome": "Jhonatan5163270", "clienteDesde": "2026-11-30" }
POST /produtos  { "nome": "Baozi de Porco", "preco": 6.50, "estoque": true }
POST /pedidos   { "clienteId": 1, "produtoId": 1, "quantidade": 12 }
```

A coleção do Postman está em `postman/BaoziStore.postman_collection.json`.
