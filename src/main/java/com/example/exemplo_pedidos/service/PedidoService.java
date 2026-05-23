package com.example.exemplo_pedidos.service;

import com.example.exemplo_pedidos.client.CalculoFreteClient;
import com.example.exemplo_pedidos.client.CalculoFreteRequestDto;
import com.example.exemplo_pedidos.client.CalculoFreteResponseDto;
import com.example.exemplo_pedidos.entity.Pedido;
import com.example.exemplo_pedidos.entity.PedidoStatus;
import com.example.exemplo_pedidos.exception.ProdutoNaoEncontradoException;
import com.example.exemplo_pedidos.repository.PedidoRepository;
import java.util.List;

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
        //passando o cep do pedido para dto
        CalculoFreteRequestDto cep=new CalculoFreteRequestDto(pedido.getCep());

        //inseriu o cep na base de dados
        //retorna ResponseEntity
        ResponseEntity<CalculoFreteResponseDto> freteResponse=calculoFreteClient.calcularFrete(cep);

        //se o frete response não tiver corpo de resposta, retorne erro
        if(!freteResponse.hasBody()) throw new ResponseStatusException(HttpStatusCode.valueOf(500), "Não foi possível calcular o frete");

        //pega o cep
        CalculoFreteResponseDto responseDto = freteResponse.getBody();

        pedido.setCep(responseDto.getCep());
        pedido.setValorFrete(responseDto.getValorFrete());

        pedido.setStatus(PedidoStatus.CRIADO);
        return pedidoRepository.save(pedido);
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
