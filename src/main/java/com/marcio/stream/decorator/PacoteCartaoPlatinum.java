package com.marcio.stream.decorator;

import com.marcio.stream.assinatura.Assinatura;

import java.math.BigDecimal;

public class PacoteCartaoPlatinum extends PacoteDecorator {

    private static final String NOME = "Pacote 4 - Cartao de credito Platinum";

    public PacoteCartaoPlatinum(Assinatura assinatura) {
        super(assinatura, NOME);
    }

    @Override
    public String getDescricao() {
        return assinatura.getDescricao() + " + cartao de credito Platinum";
    }

    @Override
    public BigDecimal getPreco() {
        return assinatura.getPreco().add(new BigDecimal("49.99"));
    }
}
