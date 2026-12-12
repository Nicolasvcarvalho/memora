# ADR 0005: Contrato entre API Java e serviço Python

**Status:** Aceito  
**Data:** 2026-12-11

## Contexto

A API (Java) aciona o serviço de processamento (Python) para extrair texto de PDFs e gerar questões. Somente a API acessa o banco de dados (ADR 0001).

É necessário definir um contrato de comunicação claro entre os serviços, evitando dependência de código compartilhado e reduzindo o risco de divergências no formato das mensagens.

## Alternativas consideradas

1. HTTP + JSON, com esquema JSON documentado.
2. gRPC + Protocol Buffers.
3. Fila de mensagens.

## Decisão

Utilizar HTTP com JSON para a comunicação entre a API Java e o serviço Python.

Todas as mensagens devem carregar um campo `versao`, permitindo identificar a versão do contrato utilizado.

Operações previstas:

- **Extração de texto:** a API envia o PDF; o serviço devolve `{ versao, texto }` ou um erro (`sem_texto`, `arquivo_invalido`).
- **Geração de questões:** a API envia `{ versao, trecho }`; o serviço devolve `{ versao, questoes: [ { topico, enunciado, alternativas, indiceCorreto } ] }`.

O formato das mensagens e seus campos devem ser documentados. A API valida as respostas recebidas com as invariantes do domínio antes de persistir os dados. Respostas fora do formato esperado são rejeitadas e geram erro.

O serviço Python não acessa o banco de dados nem compartilha classes de domínio com a API.

## Consequências positivas

- Comunicação simples de implementar e depurar.
- JSON é legível e facilita a inspeção das mensagens.
- Java e Python permanecem independentes em suas respectivas stacks.
- O contrato documentado estabelece um formato comum para os dois serviços.

## Consequências negativas

- A documentação do esquema JSON não garante, por si só, a validação automática das mensagens.
- Java e Python precisam manter suas implementações compatíveis com o contrato.
- Mudanças no formato das mensagens exigem cuidado para não quebrar a comunicação entre os serviços.
- A comunicação HTTP síncrona exige que a API aguarde a resposta do serviço Python durante a operação.

## Gatilho de revisão

Reavaliar quando a manutenção do contrato ou divergências frequentes entre Java e Python justificarem validação automática mais rígida, considerando gRPC com Protocol Buffers.

Também reavaliar se o tempo de processamento ou a necessidade de executar tarefas sem aguardar a resposta justificar uma comunicação assíncrona por fila de mensagens.