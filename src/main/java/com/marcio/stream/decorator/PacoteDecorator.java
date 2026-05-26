package com.marcio.stream.decorator;

import com.marcio.stream.assinatura.Assinatura;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

public abstract class PacoteDecorator implements Assinatura {

    protected final Assinatura assinatura;
    private final String nomePacote;

    protected PacoteDecorator(Assinatura assinatura, String nomePacote) {
        if (assinatura.possuiPacote(nomePacote)) {
            throw new IllegalArgumentException("o pacote '" + nomePacote + "' ja foi contratado.");
        }

        this.assinatura = assinatura;
        this.nomePacote = nomePacote;
    }

    @Override
    public Set<String> getPacotesContratados() {
        // Mantem os pacotes anteriores e adiciona o novo, sem permitir repeticao.
        Set<String> pacotes = new LinkedHashSet<>(assinatura.getPacotesContratados());
        pacotes.add(nomePacote);
        return Collections.unmodifiableSet(pacotes);
    }
}
