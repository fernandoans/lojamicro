# Loja Micro Serviços

Demonstração simplificada para o início de uma arquitetura de microserviços, com Java 21, Spring Boot 4.1. Contém os seguintes elementos:

![Arquitetura](arquitetura.png)

O banco utilizado é o H2 que é reiniciado a cada subida dos serviços.

## Pedido
Gerenciar os pedidos de compra, contém 2 acessos expostos:

**POST** - http://localhost:8989/micro/pedido <br/>
Cadastrar um determinado pedido com o envio dos dados para tentar realizar o pagamento.
Exemplo do corpo:
```json
{
  "id": 2,
  "descricao": "mobile",
  "qtd": 2,
  "preco": 240.50
}
```

**GET** - http://localhost:8989/micro/pedido/all <br/>
Consulta todos os pedidos cadastrados

## Pagamento
Gerenciar os pagamentos do pedido, contém 2 acessos expostos:

**POST** - http://localhost:8989/micro/pagamento <br/>
Cadastrar um determinado pagamento para o pedido.
Exemplo do corpo:
```json
{
  "idPedido": "1",
  "quantia": 200.20
}
```


**GET** - http://localhost:8989/micro/pagamento/pedido/2 <br/>
Consultar todos os pedidos cadastrados para um determinado pedido (no caso pedido 2).

## Gateway
Controlar todas as chamadas aos serviços de pedido e pagamento.

## Registro Eureka
Servidor do **Spring Eureka** que registra os microserviços, analisando se estão ou não no ar, e responsável pelas chamadas internas que os fazem conversarem entre si.

![Dashboard do Spring Eureka](eureka.png)
