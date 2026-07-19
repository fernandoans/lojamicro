package loja.micro.pedido.controller;

import loja.micro.pedido.domain.dtos.PedidoDTO;
import loja.micro.pedido.domain.dtos.TransacaoDTO;
import loja.micro.pedido.service.PedidoService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/micro/pedido")
public class PedidoController {

    private final PedidoService service;

    @PostMapping
    public ResponseEntity<TransacaoDTO> salvar(@RequestBody PedidoDTO dto) {
        return ResponseEntity.ofNullable(service.salvar(dto));
    }

    @GetMapping("/all")
    public ResponseEntity<List<PedidoDTO>> obterTodos() {
        return ResponseEntity.ofNullable(service.obterTodos());
    }
}
