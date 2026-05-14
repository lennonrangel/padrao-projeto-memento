# Padrão de Projeto Memento

Projeto desenvolvido para a disciplina de **Arquitetura e Projeto de Software**.

Este projeto demonstra a implementação do padrão comportamental **Memento**, que tem como objetivo capturar e externalizar o estado interno de um objeto sem violar o encapsulamento, permitindo que o objeto seja restaurado a esse estado mais tarde.

O padrão foi aplicado para modelar o **histórico de estados de preço de um produto**. Cada vez que o estado do `Produto` muda, ele é armazenado automaticamente numa lista interna, permitindo restaurar qualquer estado anterior pelo índice.

## Diagrama de Classes:

<img width="3664" height="1750" alt="Image" src="https://github.com/user-attachments/assets/5d96fc0c-d8a1-4a7d-b41f-2361e0da450c" />

## Estrutura

| Classe | Papel |
|---|---|
| `Produto` | Originador — armazena e restaura estados |
| `ProdutoEstado` | Interface dos estados (Memento) |
| `ProdutoEstadoNormal` | Estado concreto Singleton |
| `ProdutoEstadoPromocional` | Estado concreto Singleton |
| `ProdutoEstadoAumentado` | Estado concreto Singleton |
| `ProdutoEstadoLiquidacao` | Estado concreto Singleton |

## Funcionamento

O `Produto` mantém uma lista interna `memento` que cresce a cada `setEstado()`. O método `restauraEstado(indice)` permite voltar a qualquer estado anterior:

- `setEstado(Normal)` → memento = [Normal]
- `setEstado(Promocional)` → memento = [Normal, Promocional]
- `setEstado(Aumentado)` → memento = [Normal, Promocional, Aumentado]
- `restauraEstado(0)` → estado atual = Normal

Lança `IllegalArgumentException("Indice invalido")` se o índice for inválido.

## Vantagens

- Permite desfazer mudanças de estado sem expor o estado interno
- O histórico é mantido automaticamente a cada mudança
- Cada estado é um Singleton, garantindo consistência de memória
- Segue o princípio do Encapsulamento

## Como executar

Abrir o projeto no IntelliJ como um projeto Maven e executar os testes localizados em:

- `ProdutoTest`
