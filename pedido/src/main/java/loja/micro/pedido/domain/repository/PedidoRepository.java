package loja.micro.pedido.domain.repository;

import loja.micro.pedido.domain.dtos.PedidoDTO;
import loja.micro.pedido.domain.model.PedidoEntity;
import loja.micro.pedido.domain.model.PedidoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PedidoRepository extends JpaRepository<PedidoEntity, Integer> {
}
