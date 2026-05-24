package com.example.exemplo_pedidos.service;

import com.example.exemplo_pedidos.client.CalculoFreteClient;
import com.example.exemplo_pedidos.client.CalculoFreteRequestDto;
import com.example.exemplo_pedidos.client.CalculoFreteResponseDto;
import com.example.exemplo_pedidos.entity.Pedido;
import com.example.exemplo_pedidos.entity.PedidoStatus;
import com.example.exemplo_pedidos.exception.ProdutoNaoEncontradoException;
import com.example.exemplo_pedidos.repository.PedidoRepository;
import java.util.List;

import feign.FeignException;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final CalculoFreteClient calculoFreteClient;

    public PedidoService(PedidoRepository pedidoRepository, CalculoFreteClient freteClient, CalculoFreteClient calculoFreteClient) {
        this.pedidoRepository = pedidoRepository;

        this.calculoFreteClient = calculoFreteClient;
    }

    public Pedido criar(Pedido pedido) {
        try {
            CalculoFreteResponseDto responseDto= calculoFreteClient.calcularFrete(pedido.getCep());

            pedido.setCep(responseDto.getCep());
            pedido.setValorFrete(responseDto.getValorFrete());

            pedido.setStatus(PedidoStatus.CRIADO);
            return pedidoRepository.save(pedido);
        }catch (FeignException fe){
            throw new RuntimeException("Erro ao calcular frete. Status: " + fe.status());
        }catch (Exception e){
            throw new RuntimeException("Erro ao calcular frete. Status: " + e.getMessage());
        }
    }

    public List<CalculoFreteResponseDto> consultarApi() {
        return calculoFreteClient.listarApi();
    }

    public Pedido buscarPorId(Integer id) {
        return pedidoRepository.findById(id)
              .orElseThrow(ProdutoNaoEncontradoException::new);
    }

    public List<Pedido> buscarTodos() {
        return pedidoRepository.findAll();
    }

    public void deletarPorId(Integer id) {
        if (!pedidoRepository.existsById(id)) {
            throw new ProdutoNaoEncontradoException();
        }

        pedidoRepository.deleteById(id);
    }

    @Scheduled(fixedRate = 3000)//a cada 3 segundos
    @Scheduled(cron = "*/1 * * * *")//a cada 1 minuto
    // https://crontab.guru/
    public void agendamento(){
        System.out.println("a cada 1 minuto");
    }
}
