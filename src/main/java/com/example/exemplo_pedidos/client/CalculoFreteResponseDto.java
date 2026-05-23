package com.example.exemplo_pedidos.client;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;

public class CalculoFreteResponseDto {
    private String id;
    private String cep;
    //
    @JsonProperty("valor_frete")
    private Double valorFrete;
    private LocalDateTime creadeAt;

    public CalculoFreteResponseDto() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public Double getValorFrete() {
        return valorFrete;
    }

    public void setValorFrete(Double valorFrete) {
        this.valorFrete = valorFrete;
    }

    public LocalDateTime getCreadeAt() {
        return creadeAt;
    }

    public void setCreadeAt(LocalDateTime creadeAt) {
        this.creadeAt = creadeAt;
    }
}
