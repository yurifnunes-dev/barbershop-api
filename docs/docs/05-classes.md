# 05 - Classes

## Classes do sistema
- Cliente: nome, telefone, email, senha
- Barbeiro: nome, telefone, email, senha, administrador
- Servico: nome, preco
- Agendamento: cliente, barbeiro, servico, dataHora, status
- StatusAgendamento (enum): PENDENTE, CONCLUIDO, CANCELADO

## Diagrama

```mermaid
classDiagram
    class Cliente {
        String nome
        String telefone
        String email
        String senha
    }

    class Barbeiro {
        String nome
        String telefone
        String email
        String senha
        boolean administrador
    }

    class Servico {
        String nome
        BigDecimal preco
    }

    class Agendamento {
        Cliente cliente
        Barbeiro barbeiro
        Servico servico
        LocalDateTime dataHora
        StatusAgendamento status
    }

    class StatusAgendamento {
        <<enumeration>>
        PENDENTE
        CONCLUIDO
        CANCELADO
    }

    Cliente "1" --> "N" Agendamento
    Barbeiro "1" --> "N" Agendamento
    Servico "1" --> "N" Agendamento
    Agendamento --> StatusAgendamento
```
