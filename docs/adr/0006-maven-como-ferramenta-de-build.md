# ADR 0006: Maven como ferramenta de build

**Status:** Aceito   
**Data:** 2026-12-15

## Contexto

A API Java precisa de um build reproduzível: dependências, compilação, testes e empacotamento. O projeto é pequeno e usará Spring Boot.

## Alternativas consideradas

1. Maven.
2. Gradle.

## Decisão

Maven, com versões de dependências e plugins fixadas no `pom.xml`. Testes com JUnit 5 e AssertJ.

## Consequências positivas

- Configuração declarativa e convenção forte.
- Documentação direta com Spring Boot.

## Consequências negativas

- XML verboso e pouco flexível para customizações.
- Plugins padrão do Maven 3.8.7 são antigos; é obrigatório fixar versões (o compilador padrão ignorava `maven.compiler.release`).

## Gatilho de revisão

Reavaliar se o build exigir customizações que o Maven torne custosas.