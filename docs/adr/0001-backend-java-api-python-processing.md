# ADR 0001: API em Java e processamento em Python

**Status:** Aceito
**Data:** 2026-12-11

## Contexto

O MEMORA precisa de uma API com regras de negócio e persistência, e de
processamento de PDF e integração com modelos de linguagem. Há preferência
pelo ecossistema Java para APIs e pelo ecossistema Python para IA.

## Alternativas consideradas

1. Tudo em Python (FastAPI).
2. Tudo em Java (Spring Boot).
3. API em Java (Spring Boot) e processamento em Python.

## Decisão

Opção 3. A API, as regras do aluno e a persistência ficam em Java. A
extração de PDF e a integração com LLM ficam em um serviço Python.
Apenas o serviço Java acessa o banco de dados.

## Consequências positivas

- Cada linguagem atua onde seu ecossistema é mais forte.
- Dados do aluno concentrados em um único serviço.

## Consequências negativas

- Dois ambientes de build, dependências e conjuntos de testes.
- CI mais complexo.
- Falhas de comunicação entre serviços (rede, timeout, formato).
- Maior carga de manutenção para uma pessoa.

## Gatilho de revisão

Reavaliar se mais de um terço das mudanças exigir alterar os dois serviços
ou se o custo de manutenção superar o benefício.