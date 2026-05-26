package com.marcio.stream.assinatura;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.Set;

public class AssinaturaBase implements Assinatura {

    @Override
    public String getDescricao() {
        return "Assinatura Base: assistir videos em um unico dispositivo";
    }

    @Override
    public BigDecimal getPreco() {
        return new BigDecimal("9.99");
    }

    @Override
    public Set<String> getPacotesContratados() {
        // A assinatura base nao possui pacotes opcionais.
        return Collections.emptySet();
    }
}
