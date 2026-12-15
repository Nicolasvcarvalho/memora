# Modelo de domínio do MVP

Modelo conceitual e lógico. O modelo físico (tabelas) é definido na camada de persistência.

## Entidades

| Entidade | Campos principais | Regras (invariantes) |
|---|---|---|
| Aluno | id, nome | nome não vazio |
| Material | id, alunoId, nomeArquivo, texto, enviadoEm | texto não vazio; pertence a um aluno |
| Topico | id, nome | nome não vazio; nome único após normalização (minúsculas, sem espaços extras) |
| Questao | id, materialId, topicoId, enunciado, alternativas, indiceCorreto | enunciado não vazio; de 2 a 5 alternativas com texto não vazio; exatamente uma correta; índice dentro do intervalo|
| Resposta | id, alunoId, questaoId, alternativaEscolhida, correta, respondidaEm | alternativa dentro do intervalo; `correta` é calculada pelo sistema a partir do gabarito, nunca recebida do cliente |

## Objetos de valor

- Alternativa (texto).
- Alternativa escolhida em uma resposta.

## Relações

- Aluno 1—N Material
- Material 1—N Questao
- Topico 1—N Questao
- Questao 1—N Resposta
- Aluno 1—N Resposta

## Dificuldade

Não é entidade: é calculada por consulta sobre Resposta, agrupada por tópico, conforme a definição em `docs/product/use-cases.md`.

## Interface do repositório

- Salvar e buscar Aluno, Material e Questao.
- Registrar Resposta.
- Listar respostas de um aluno agrupadas por tópico.

## Grain

Cada resposta é registrada individualmente (menor grain), permitindo recalcular a dificuldade com outras regras.