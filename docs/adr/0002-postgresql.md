# ADR 0002: PostgreSQL como banco de dados

**Status:** Aceito
**Data:** 2026-12-11

## Contexto

O MEMORA precisa armazenar materiais, questões, respostas e o histórico de
acertos e erros por tópico. O diagnóstico depende de consultas agregadas
(por exemplo, erros agrupados por tópico).

## Alternativas consideradas

1. SQLite.
2. PostgreSQL.

## Decisão

PostgreSQL, acessado apenas pelo serviço Java.

## Consequências positivas

- SQL robusto para consultas agregadas do diagnóstico.
- Suporte a vários alunos no futuro sem troca de banco.
- Extensão pgvector disponível caso busca vetorial seja necessária.

## Consequências negativas

- Exige executar um servidor (por exemplo, em contêiner) desde o início.

## Gatilho de revisão

Reavaliar se a operação do servidor se mostrar desproporcional ao volume
de dados do projeto.