package loja.micro.pagamento.controller;

import loja.micro.pagamento.domain.dtos.PagamentoDTO;
import loja.micro.pagamento.service.PagamentoService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/micro/pagamento")
public class PagamentoController {

    private PagamentoService service;

    @PostMapping
    public ResponseEntity<PagamentoDTO> salvar(@RequestBody PagamentoDTO dto) {
        return ResponseEntity.ofNullable(service.salvar(dto));
    }

    @GetMapping("/pedido/{idPedido}")
    public ResponseEntity<List<PagamentoDTO>> obterPorPedido(@PathVariable int idPedido) {
        return ResponseEntity.ofNullable(service.obterPorPedido(idPedido));
    }
}
