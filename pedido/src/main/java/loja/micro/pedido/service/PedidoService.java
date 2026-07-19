package loja.micro.pedido.service;

import loja.micro.pedido.domain.dtos.PagamentoDTO;
import loja.micro.pedido.domain.dtos.PagamentoRetornoDTO;
import loja.micro.pedido.domain.dtos.PedidoDTO;
import loja.micro.pedido.domain.dtos.TransacaoDTO;
import loja.micro.pedido.domain.model.PedidoEntity;
import loja.micro.pedido.domain.mapper.PedidoMapper;
import loja.micro.pedido.domain.repository.PedidoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@AllArgsConstructor
@Service
public class PedidoService {

    private final PedidoRepository repository;
    private final RestTemplate restTemplate;

    public TransacaoDTO salvar(PedidoDTO dto) {
        PedidoEntity entity = PedidoMapper.INSTANCE.toEntity(dto);
        PagamentoDTO pagamentoDTO = new PagamentoDTO(
                entity.getId(),
                entity.getPreco() * entity.getQtd()
        );
        // Proceder o Pagamento
        PagamentoRetornoDTO pagamentoRetornoDTO = restTemplate.postForObject("http://PAGAMENTO-SERVICE/micro/pagamento", pagamentoDTO, PagamentoRetornoDTO.class);

        // Salvar o Pedido
        PedidoDTO pedidoRetornodto = PedidoMapper.INSTANCE.toDto(repository.save(entity));

        // Montar Resposta
        return new TransacaoDTO(pedidoRetornodto, pagamentoRetornoDTO);
    }

    public List<PedidoDTO> obterTodos() {
        return repository.findAll().stream()
            .map(PedidoMapper.INSTANCE::toDto)
            .toList();
    }
}
