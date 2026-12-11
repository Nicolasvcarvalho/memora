# Casos de uso do MVP

## Atores

- **Aluno:** ator principal. No MVP há um único aluno, mas os dados carregam o identificador do aluno.
- **Serviço de processamento (Python):** ator de sistema, acionado pela API.

## Casos de uso

| # | Caso de uso | Ator | Fluxo principal | Exceções e alternativas |
|---|---|---|---|---|
| UC1 | Enviar material | Aluno | O aluno envia um PDF; o sistema extrai o texto e registra o material | PDF sem texto selecionável (rejeitado, sem OCR); arquivo que não é PDF; arquivo vazio |
| UC2 | Gerar questões de um trecho | Aluno, serviço de processamento | O aluno escolhe um trecho; a API solicita as questões ao serviço; as questões retornam com tópico e gabarito | Serviço indisponível; trecho vazio; resposta do serviço fora do formato esperado |
| UC3 | Responder e ver gabarito | Aluno | O aluno escolhe uma alternativa; o sistema registra a resposta e mostra o gabarito | Questão respondida novamente: cada tentativa é registrada como nova resposta |
| UC4 | Ver erros por tópico | Aluno | O sistema agrupa as respostas erradas por tópico | Aluno sem nenhuma resposta |
| UC5 | Ver tópicos a revisar | Aluno | O sistema lista os tópicos com dificuldade acima do limite | Nenhum tópico atinge o critério |

## Definições de negócio

### Dificuldade de um tópico

Taxa de erro do aluno no tópico: respostas erradas ÷ total de respostas.

Um tópico é marcado como **a revisar** quando:

- a taxa de erro é maior ou igual a 50%; e
- há pelo menos 3 respostas no tópico.

Os limites (50% e 3 respostas) são valores iniciais e podem ser revistos. Como cada resposta é registrada individualmente, a regra pode mudar sem perda de dados.

### Respostas repetidas

Uma questão pode ser respondida mais de uma vez. Todas as tentativas entram no cálculo da dificuldade.

## Questões em aberto

- Padronização dos nomes de tópico: tópicos gerados em momentos diferentes podem divergir em nome para o mesmo assunto.