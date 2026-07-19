package loja.micro.pedido.domain.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

public record PagamentoDTO (
    Integer idPedido,
    Double quantia
) { }