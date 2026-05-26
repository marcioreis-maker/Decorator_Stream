package com.marcio.stream.decorator;

import com.marcio.stream.assinatura.Assinatura;

import java.math.BigDecimal;

public class PacoteCaixaSurpresa extends PacoteDecorator {

    private static final String NOME = "Pacote 3 - Caixa surpresa";

    public PacoteCaixaSurpresa(Assinatura assinatura) {
        super(assinatura, NOME);
    }

    @Override
    public String getDescricao() {
        return assinatura.getDescricao() + " + caixa surpresa com produtos de filmes e series";
    }

    @Override
    public BigDecimal getPreco() {
        return assinatura.getPreco().add(new BigDecimal("29.99"));
    }
}
