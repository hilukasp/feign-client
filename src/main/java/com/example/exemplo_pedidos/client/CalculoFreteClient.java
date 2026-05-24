package com.example.exemplo_pedidos.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//criando o suposto corpo de resposta
//ao chamar essa interface vai chamar url
@FeignClient(name = "calculo-frete", url = "https://6a0f6452d2a9857070353ab7.mockapi.io/api/v1")
@EnableScheduling //agenda metod
public interface CalculoFreteClient {

    //ao chamar o metod calcularFrete ele vai fazer uma requisição para /fretes da API
    //o Feign client não aceita o parametro puro, ele só aceita parametros enviados por http
    @PostMapping("/fretes")
    CalculoFreteResponseDto calcularFrete(
            String cep

    );

    @GetMapping("/fretes")
    List<CalculoFreteResponseDto> listarApi(
    );

    @GetMapping("/fretes/{id}")
    ResponseEntity<CalculoFreteResponseDto> buscarApi(
            @RequestBody CalculoFreteRequestDto request
    );

    @PutMapping("/fretes/{id}")
    ResponseEntity<CalculoFreteResponseDto> atualizarApi(
            @RequestBody CalculoFreteRequestDto request
    );

    @DeleteMapping("/fretes/{id}")
    ResponseEntity<CalculoFreteResponseDto> deletarApi(
            @RequestBody CalculoFreteRequestDto request
    );


}
