package loja.micro.pagamento.domain.repository;

import loja.micro.pagamento.domain.dtos.PagamentoDTO;
import loja.micro.pagamento.domain.model.PagamentoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PagamentoRepository extends JpaRepository<PagamentoEntity, Integer> {
    List<PagamentoEntity> findByIdPedido(int idPedido);
}
