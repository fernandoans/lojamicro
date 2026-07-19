package loja.micro.pagamento.domain.dtos;

public record PagamentoDTO(
  Integer id,
  String status,
  String idTransacao,
  Integer idPedido,
  Double quantia
) { }
