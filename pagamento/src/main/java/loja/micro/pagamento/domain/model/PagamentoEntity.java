package loja.micro.pagamento.domain.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Table(name = "TB_PAGAMENTO")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class PagamentoEntity {
    @Id
    @GeneratedValue
    @Column(name = "ID_PAGAMENTO")
    private Integer id;
    @Column(name = "DS_STATUS")
    private String status;
    @Column(name = "ID_TRANSACAO")
    private String idTransacao;
    @Column(name = "ID_PEDIDO")
    private Integer idPedido;
    @Column(name = "VL_QUANTIA")
    private Double quantia;

}