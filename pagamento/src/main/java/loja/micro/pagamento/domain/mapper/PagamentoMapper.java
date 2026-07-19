package loja.micro.pagamento.domain.mapper;

import loja.micro.pagamento.domain.dtos.PagamentoDTO;
import loja.micro.pagamento.domain.model.PagamentoEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface PagamentoMapper {
    PagamentoMapper INSTANCE = Mappers.getMapper(PagamentoMapper.class);

    // O MapStruct entende automaticamente que descricao() mapeia para getDescricao()
    PagamentoEntity toEntity(PagamentoDTO dto);

    PagamentoDTO toDto(PagamentoEntity entity);
}
