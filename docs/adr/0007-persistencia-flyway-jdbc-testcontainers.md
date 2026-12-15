# ADR 0007: Persistência com Flyway, JDBC e Testcontainers

**Status:** Aceito  
**Data:** 2026-12-15

## Contexto

O domínio (Java puro) precisa ser persistido em PostgreSQL (ADR 0002) de forma reproduzível, sem acoplar o domínio a um framework de persistência.

## Alternativas consideradas

1. Migrations: Flyway ou Liquibase.
2. Acesso a dados: JDBC ou JPA/Hibernate.
3. Identificadores: gerados pelo banco ou UUID gerado pela aplicação.
4. Testes de integração: Testcontainers ou banco compartilhado local.

## Decisão

- Flyway, com migrations em SQL puro versionadas.
- JDBC (Spring JdbcClient/JdbcTemplate); o domínio não recebe anotações de persistência.
- Identificadores `BIGINT GENERATED ALWAYS AS IDENTITY`, gerados pelo banco.
- Testcontainers com PostgreSQL real nos testes de integração.
- Restrições no banco (`NOT NULL`, `CHECK`, `UNIQUE`, chaves estrangeiras) como segunda barreira das invariantes do domínio.
- Alternativas da questão guardadas como `TEXT[]`.

## Consequências positivas

- Esquema reproduzível a partir das migrations.
- SQL explícito e domínio sem dependência de framework.
- Testes rodam contra o mesmo banco da produção.

## Consequências negativas

- Mapeamento entre linhas e objetos escrito à mão.
- O id só existe depois de salvar.
- Testes de integração exigem Docker.
- `TEXT[]` impede consultar alternativas individualmente sem nova migration.
- Regra de alternativa escolhida dentro do intervalo da questão fica só no domínio.

## Gatilho de revisão

Reavaliar JPA se o código de mapeamento se tornar repetitivo demais; reavaliar `TEXT[]` se surgir consulta por alternativa.