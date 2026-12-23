package com.yurifnunes.barbershop.model;

import java.math.BigDecimal;

public class Servico {

    private String nome;
    private BigDecimal preco;

    public Servico(String nome, BigDecimal preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public String getNome() {
        return nome;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}