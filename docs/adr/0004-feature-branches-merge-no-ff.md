# ADR 0004: Feature branches com merge sem fast-forward

**Status:** Aceito
**Data:** 2026-12-11

## Contexto

O projeto é individual e evolui por pequenas entregas. É preciso isolar cada
funcionalidade e manter a integração visível no histórico.

## Alternativas consideradas

1. Desenvolvimento direto na branch principal (trunk-based).
2. Uma branch por funcionalidade, integrada com `merge --no-ff`.

## Decisão

Uma branch por funcionalidade, criada antes do primeiro código e integrada
com `git merge --no-ff`. Commits em português seguindo Conventional Commits.
Pull Requests são opcionais.

## Consequências positivas

- Funcionalidades isoladas e histórico com marcos de integração.
- A branch principal permanece estável.

## Consequências negativas

- Mais comandos que o desenvolvimento direto na principal.

## Gatilho de revisão

Reavaliar quando houver CI e testes sólidos que justifiquem um fluxo mais curto.