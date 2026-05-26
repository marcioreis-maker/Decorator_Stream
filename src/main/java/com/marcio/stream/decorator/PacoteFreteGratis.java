package com.marcio.stream.decorator;

import com.marcio.stream.assinatura.Assinatura;

import java.math.BigDecimal;

public class PacoteFreteGratis extends PacoteDecorator {

    private static final String NOME = "Pacote 2 - Frete gratis";

    public PacoteFreteGratis(Assinatura assinatura) {
        super(assinatura, NOME);
    }

    @Override
    public String getDescricao() {
        return assinatura.getDescricao() + " + frete gratis em produtos";
    }

    @Override
    public BigDecimal getPreco() {
        return assinatura.getPreco().add(new BigDecimal("9.99"));
    }
}
