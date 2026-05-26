package com.marcio.stream.assinatura;

import java.math.BigDecimal;
import java.util.Set;

public interface Assinatura {

    // Componente principal do Decorator: todos os tipos de assinatura seguem este contrato.
    String getDescricao();

    BigDecimal getPreco();

    Set<String> getPacotesContratados();

    default boolean possuiPacote(String pacote) {
        return getPacotesContratados().contains(pacote);
    }
}
