# Baozi Store — API REST
Projeto acadêmico para a disciplina Desenvolvimento Web Back-End.

## Tecnologias
Java 21, Spring Boot 3.5.7, Spring Web, Spring Data JPA, H2, Maven e Postman.

## Execução
Abra esta pasta no IntelliJ IDEA, aguarde o Maven baixar as dependências e execute `BaoziStoreApplication.java`. A API ficará disponível em `http://localhost:8080`.

O H2 utilizado é em memória; os dados são apagados quando a aplicação é encerrada.

## Console H2
URL: `http://localhost:8080/h2-console`
JDBC URL: `jdbc:h2:mem:baozidb`
Usuário: `sa`
Senha: (vazia)

## Endpoints
Para cada recurso existem:
- POST `/clientes`, `/produtos`, `/pedidos`
- GET `/clientes`, `/produtos`, `/pedidos`
- GET `/{id}` em cada recurso
- DELETE `/{id}` em cada recurso

## JSON de exemplo
Cliente:
```json
{"nome":"JUSTINO GUILHERME DE NOVAIS SANTOS5271625","clienteDesde":"2026-11-30"}
```
Produto:
```json
{"nome":"Pão Chinês Tradicional","preco":8.50,"estoque":true}
```
Pedido (use os IDs retornados pelos cadastros):
```json
{"clienteId":1,"produtoId":1,"quantidade":3}
```

O serviço de pedidos verifica se o cliente e o produto existem antes de registrar a compra.
