package loja.micro.pedido.domain.dtos;

public record TransacaoDTO(
  PedidoDTO pedido,
  PagamentoRetornoDTO pagamento
) {
}
