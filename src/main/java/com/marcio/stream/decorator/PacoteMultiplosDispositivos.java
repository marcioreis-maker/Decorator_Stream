package com.marcio.stream.decorator;

import com.marcio.stream.assinatura.Assinatura;

import java.math.BigDecimal;

public class PacoteMultiplosDispositivos extends PacoteDecorator {

    private static final String NOME = "Pacote 1 - Varios dispositivos";

    public PacoteMultiplosDispositivos(Assinatura assinatura) {
        super(assinatura, NOME);
    }

    @Override
    public String getDescricao() {
        return assinatura.getDescricao() + " + assistir videos em varios dispositivos";
    }

    @Override
    public BigDecimal getPreco() {
        return assinatura.getPreco().add(new BigDecimal("19.99"));
    }
}
