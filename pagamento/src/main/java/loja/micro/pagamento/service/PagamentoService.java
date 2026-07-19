package loja.micro.pagamento.service;

import loja.micro.pagamento.domain.dtos.PagamentoDTO;
import loja.micro.pagamento.domain.mapper.PagamentoMapper;
import loja.micro.pagamento.domain.model.PagamentoEntity;
import loja.micro.pagamento.domain.repository.PagamentoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;

@AllArgsConstructor
@Service
public class PagamentoService {
    private PagamentoRepository repository;

    public PagamentoDTO salvar(PagamentoDTO dto) {
        PagamentoEntity entity = PagamentoMapper.INSTANCE.toEntity(dto);
        entity.setIdTransacao(UUID.randomUUID().toString());
        entity.setStatus(processarPagamento());
        return PagamentoMapper.INSTANCE.toDto(repository.save(entity));
    }

    // Este simula uma chamada a um serviço de pagamento qualquer: Paypal, Paytm, ...
    public String processarPagamento() {
        return new Random().nextBoolean()?"sucesso":"falhou";
    }

    public List<PagamentoDTO> obterPorPedido(int idPedido) {
        return repository.findByIdPedido(idPedido).stream()
            .map(PagamentoMapper.INSTANCE::toDto)
            .toList();
    }
}
