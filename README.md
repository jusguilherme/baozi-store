# Baozi Store — API REST

Projeto acadêmico desenvolvido para a disciplina de Desenvolvimento Web Back-End.

## Tecnologias utilizadas

- Java 21
- Spring Boot 3.5.7
- Spring Web
- Spring Data JPA
- Banco de dados H2
- Maven
- Postman

## Como executar o projeto

1. Abra o projeto no IntelliJ IDEA.
2. Aguarde o Maven baixar as dependências.
3. Localize e execute a classe `BaoziStoreApplication.java`.
4. A API estará disponível em:

`http://localhost:8080`

**Observação:** O banco H2 é utilizado em memória. Portanto, os dados são apagados quando a aplicação é encerrada.

## Console H2

- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:baozidb`
- Usuário: `sa`
- Senha: deixar em branco.

## Endpoints disponíveis

| Método | Rota | Descrição |
|---|---|---|
| POST | `/clientes` | Cadastrar cliente |
| GET | `/clientes` | Listar clientes |
| GET | `/clientes/{id}` | Buscar cliente por ID |
| DELETE | `/clientes/{id}` | Excluir cliente |
| POST | `/produtos` | Cadastrar produto |
| GET | `/produtos` | Listar produtos |
| GET | `/produtos/{id}` | Buscar produto por ID |
| DELETE | `/produtos/{id}` | Excluir produto |
| POST | `/pedidos` | Cadastrar pedido |
| GET | `/pedidos` | Listar pedidos |
| GET | `/pedidos/{id}` | Buscar pedido por ID |
| DELETE | `/pedidos/{id}` | Excluir pedido |

## Exemplos de requisições JSON

**Cliente**

```json
{
  "nome": "Cliente Exemplo",
  "clienteDesde": "2026-11-30"
}
```

**Produto**

```json
{
  "nome": "Pão Chinês Tradicional",
  "preco": 8.50,
  "estoque": true
}
```

**Pedido**

Utilize os IDs retornados pelos cadastros de clientes e produtos.

```json
{
  "clienteId": 1,
  "produtoId": 1,
  "quantidade": 3
}
```

## Regras de negócio

O serviço de pedidos verifica se o cliente e o produto informados existem antes de registrar a compra.
