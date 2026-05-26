package com.marcio.stream;

import com.marcio.stream.assinatura.Assinatura;
import com.marcio.stream.assinatura.AssinaturaBase;
import com.marcio.stream.decorator.PacoteCashBack;
import com.marcio.stream.decorator.PacoteCaixaSurpresa;
import com.marcio.stream.decorator.PacoteCartaoPlatinum;
import com.marcio.stream.decorator.PacoteFreteGratis;
import com.marcio.stream.decorator.PacoteMultiplosDispositivos;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

@SpringBootApplication
public class DecoratorStreamApplication {

    private static final NumberFormat MOEDA = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));

    public static void main(String[] args) {
        // Exemplo 1: usuario escolheu apenas a assinatura base.
        Assinatura assinaturaBase = new AssinaturaBase();
        exibirResumo("Assinatura somente com o stream", assinaturaBase);

        // Exemplo 2: usuario escolheu a assinatura base e alguns pacotes opcionais.
        Assinatura assinaturaComPacotes = new AssinaturaBase();
        assinaturaComPacotes = new PacoteMultiplosDispositivos(assinaturaComPacotes);
        assinaturaComPacotes = new PacoteFreteGratis(assinaturaComPacotes);
        assinaturaComPacotes = new PacoteCaixaSurpresa(assinaturaComPacotes);
        assinaturaComPacotes = new PacoteCartaoPlatinum(assinaturaComPacotes);
        assinaturaComPacotes = new PacoteCashBack(assinaturaComPacotes);
        exibirResumo("Assinatura com pacotes escolhidos", assinaturaComPacotes);

        // Exemplo 3: regra do enunciado impedindo pacote repetido.
        try {
            new PacoteCashBack(assinaturaComPacotes);
        } catch (IllegalArgumentException e) {
            System.out.println("\nTentativa de pacote repetido: " + e.getMessage());
        }
    }

    private static void exibirResumo(String titulo, Assinatura assinatura) {
        BigDecimal preco = assinatura.getPreco();

        System.out.println("\n" + titulo);
        System.out.println("Descricao: " + assinatura.getDescricao());
        System.out.println("Pacotes contratados: " + assinatura.getPacotesContratados());
        System.out.println("Valor total: " + MOEDA.format(preco));
    }
}
