package com.marcio.stream.decorator;

import com.marcio.stream.assinatura.Assinatura;

import java.math.BigDecimal;

public class PacoteCashBack extends PacoteDecorator {

    private static final String NOME = "Pacote 5 - Cash Back";

    public PacoteCashBack(Assinatura assinatura) {
        super(assinatura, NOME);
    }

    @Override
    public String getDescricao() {
        return assinatura.getDescricao() + " + compra com Cash Back";
    }

    @Override
    public BigDecimal getPreco() {
        return assinatura.getPreco().add(new BigDecimal("19.99"));
    }
}
