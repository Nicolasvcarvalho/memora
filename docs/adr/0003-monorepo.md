# ADR 0003: Monorepo

**Status:** Aceito
**Data:** 2026-12-11

## Contexto

O projeto tem dois componentes executáveis (API Java e serviço Python de
processamento) cujo contrato de comunicação tende a mudar dos dois lados
ao mesmo tempo, além da documentação.

## Alternativas consideradas

1. Um repositório por componente.
2. Um único repositório com cada componente em sua pasta.

## Decisão

Um único repositório. A API e o serviço de processamento ficam em pastas
próprias; a documentação fica em `docs/`.

## Consequências positivas

- Mudanças de contrato entre serviços em um único commit.
- Um só lugar para quem avalia o projeto.

## Consequências negativas

- O repositório cresce com o tempo.
- CI precisa distinguir qual componente mudou.

## Gatilho de revisão

Reavaliar se um componente passar a ter ciclo de vida ou equipe próprios.