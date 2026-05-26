# UML - Decorator Stream

```mermaid
classDiagram
    class DecoratorStreamApplication {
        +main(String[] args)
    }

    class Assinatura {
        <<interface>>
        +getDescricao() String
        +getPreco() BigDecimal
        +getPacotesContratados() Set~String~
        +possuiPacote(String pacote) boolean
    }

    class AssinaturaBase {
        +getDescricao() String
        +getPreco() BigDecimal
        +getPacotesContratados() Set~String~
    }

    class PacoteDecorator {
        <<abstract>>
        #assinatura Assinatura
        -nomePacote String
        +getPacotesContratados() Set~String~
    }

    class PacoteMultiplosDispositivos {
        +getDescricao() String
        +getPreco() BigDecimal
    }

    class PacoteFreteGratis {
        +getDescricao() String
        +getPreco() BigDecimal
    }

    class PacoteCaixaSurpresa {
        +getDescricao() String
        +getPreco() BigDecimal
    }

    class PacoteCartaoPlatinum {
        +getDescricao() String
        +getPreco() BigDecimal
    }

    class PacoteCashBack {
        +getDescricao() String
        +getPreco() BigDecimal
    }

    Assinatura <|.. AssinaturaBase
    Assinatura <|.. PacoteDecorator
    PacoteDecorator <|-- PacoteMultiplosDispositivos
    PacoteDecorator <|-- PacoteFreteGratis
    PacoteDecorator <|-- PacoteCaixaSurpresa
    PacoteDecorator <|-- PacoteCartaoPlatinum
    PacoteDecorator <|-- PacoteCashBack
    PacoteDecorator o-- Assinatura
    DecoratorStreamApplication ..> Assinatura
```
