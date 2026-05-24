package com.example.exemplo_pedidos.controller;

import com.example.exemplo_pedidos.client.CalculoFreteResponseDto;
import com.example.exemplo_pedidos.dto.PedidoRequest;
import com.example.exemplo_pedidos.dto.PedidoResponse;
import com.example.exemplo_pedidos.entity.Pedido;
import com.example.exemplo_pedidos.mapper.PedidoMapper;
import com.example.exemplo_pedidos.service.PedidoService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @PostMapping
    public ResponseEntity<PedidoResponse> create(@RequestBody PedidoRequest request) {
        Pedido pedido = PedidoMapper.toEntity(request);
        Pedido saved = pedidoService.criar(pedido);
        return ResponseEntity.status(HttpStatus.CREATED).body(PedidoMapper.toResponse(saved));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoResponse> getById(@PathVariable Integer id) {
        Pedido pedido = pedidoService.buscarPorId(id);
        return ResponseEntity.ok(PedidoMapper.toResponse(pedido));
    }

    @GetMapping
    public ResponseEntity<List<PedidoResponse>> getAll() {
        List<Pedido> pedidos = pedidoService.buscarTodos();
        List<PedidoResponse> responses = pedidos.stream()
              .map(PedidoMapper::toResponse)
              .toList();
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/apiexterna")
    public ResponseEntity<List<CalculoFreteResponseDto>> consultarAPI() {
        List<CalculoFreteResponseDto> lista = pedidoService.consultarApi();
        return ResponseEntity.ok(lista);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        pedidoService.deletarPorId(id);
        return ResponseEntity.notFound().build();
    }
}
