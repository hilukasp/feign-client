package com.example.exemplo_pedidos.repository;

import com.example.exemplo_pedidos.entity.Pedido;
import com.example.exemplo_pedidos.entity.PedidoStatus;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Integer> {

    List<Pedido> findByCriadoEmBeforeAndStatus(LocalDateTime dataHora, PedidoStatus status);
}
