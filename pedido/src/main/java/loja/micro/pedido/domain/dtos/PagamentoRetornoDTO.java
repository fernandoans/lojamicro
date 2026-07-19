package loja.micro.pedido.domain.dtos;

public record PagamentoRetornoDTO(
    Integer id,
    String status,
    String idTransacao,
    Integer idPedido,
    Double quantia
) {
}
