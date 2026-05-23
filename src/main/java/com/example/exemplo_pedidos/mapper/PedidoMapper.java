package com.example.exemplo_pedidos.mapper;

import com.example.exemplo_pedidos.dto.PedidoRequest;
import com.example.exemplo_pedidos.dto.PedidoResponse;
import com.example.exemplo_pedidos.entity.Pedido;

public final class PedidoMapper {

    private PedidoMapper() {
    }

    public static Pedido toEntity(PedidoRequest request) {
        if (request == null) {
            return null;
        }

        Pedido pedido = new Pedido();
        pedido.setProduto(request.getProduto());
        pedido.setValor(request.getValor());
        pedido.setCep(request.getCep());
        return pedido;
    }

    public static PedidoResponse toResponse(Pedido pedido) {
        if (pedido == null) {
            return null;
        }

        PedidoResponse response = new PedidoResponse();
        response.setId(pedido.getId());
        response.setProduto(pedido.getProduto());
        response.setValor(pedido.getValor());
        response.setValorFrete(pedido.getValorFrete());
        response.setStatus(pedido.getStatus());
        response.setCep(pedido.getCep());

        return response;
    }
}
