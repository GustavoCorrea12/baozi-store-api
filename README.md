# Baozi Store API

API REST desenvolvida para a Atividade Prática da disciplina de **Desenvolvimento Web Back-End** (UNINTER). 

O sistema simula o controle básico de vendas da **Baozi Store**, uma loja de pão chinês, permitindo cadastrar clientes, produtos e registrar pedidos usando Java e Spring Boot.

### Tecnologias usadas
* Java 21
* Spring Boot 3
* Spring Data JPA
* Banco H2 (em memória)
* Maven
* Postman (para os testes das requisições)

### Estrutura do projeto
O projeto foi organizado no padrão MVC com três entidades principais:
* **Cliente:** guarda o `id`, `nome` e a data de cadastro (`clienteDesde`).
* **Produto:** guarda o `id`, `nome`, `preco` e se tem em `estoque`.
* **Pedido:** vincula um `Cliente` e um `Produto` (`@ManyToOne`), além da `quantidade` comprada.

### Endpoints da API (`http://localhost:8080`)

**Clientes**
* `POST /clientes` - Cadastra um cliente
* `GET /clientes` - Lista todos os clientes
* `GET /clientes/{id}` - Busca um cliente por ID
* `DELETE /clientes/{id}` - Apaga um cliente

**Produtos**
* `POST /produtos` - Cadastra um produto
* `GET /produtos` - Lista todos os produtos
* `GET /produtos/{id}` - Busca um produto por ID
* `DELETE /produtos/{id}` - Apaga um produto

**Pedidos**
* `POST /pedidos` - Registra um pedido
* `GET /pedidos` - Lista todos os pedidos
* `GET /pedidos/{id}` - Busca um pedido por ID
* `DELETE /pedidos/{id}` - Apaga um pedido

*(Obs.: se um cliente ou produto já estiver em um pedido, é preciso apagar o pedido antes de conseguir excluir o cliente ou o produto).*

### Como rodar o projeto
1. Ter o Java 21 instalado na máquina.
2. Clonar o repositório:
   ```bash
   git clone: https://github.com/GustavoCorrea12/baozi-store-api.git

Gustavo Correa dos Santos - 5154853