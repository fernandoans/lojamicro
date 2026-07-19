package loja.micro.pedido.domain.dtos;

public record PedidoDTO(
  Integer id,
  String descricao,
  Integer qtd,
  Double preco
) { }
