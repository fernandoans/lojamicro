package loja.micro.pedido.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Table(name = "TB_PEDIDO")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class PedidoEntity {
    @Id
    @Column(name = "ID_PEDIDO")
    private Integer id;
    @Column(name = "DS_PRODUTO")
    private String descricao;
    @Column(name = "VL_QUANTIDADE")
    private Integer qtd;
    @Column(name = "VL_PRECO")
    private Double preco;
}
