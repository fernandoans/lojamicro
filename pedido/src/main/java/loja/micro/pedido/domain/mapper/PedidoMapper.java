package loja.micro.pedido.domain.mapper;

import loja.micro.pedido.domain.dtos.PedidoDTO;
import loja.micro.pedido.domain.model.PedidoEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface PedidoMapper {
    PedidoMapper INSTANCE = Mappers.getMapper(PedidoMapper.class);

    // O MapStruct entende automaticamente que descricao() mapeia para getDescricao()
    PedidoEntity toEntity(PedidoDTO dto);

    PedidoDTO toDto(PedidoEntity entity);
}
