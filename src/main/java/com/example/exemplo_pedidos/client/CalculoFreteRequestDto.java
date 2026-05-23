package com.example.exemplo_pedidos.client;

public class CalculoFreteRequestDto {
    public CalculoFreteRequestDto(String cep) {
        this.cep = cep;
    }

    public CalculoFreteRequestDto() {
    }

    private String cep;

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }
}
