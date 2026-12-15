package dev.nicolas.memora.domain;

import java.util.List;

public class Questao {

    private final String enunciado;
    private final List<String> alternativas;
    private final int indiceCorreto;

    private static final int MIN_ALTERNATIVAS = 2;
    private static final int MAX_ALTERNATIVAS = 5;

    public Questao(String enunciado, List<String> alternativas, int indiceCorreto) {
        if (alternativas == null || alternativas.size() < MIN_ALTERNATIVAS || alternativas.size() > MAX_ALTERNATIVAS) {
            throw new IllegalArgumentException("A questão deve ter de 2 a 5 alternativas");
        }
        for (String alternativa: alternativas) {
            if (alternativa == null || alternativa.isBlank()) {
                throw new IllegalArgumentException("As alternativas não podem ser vazias");
            }
        }
        if (indiceCorreto < 0 || indiceCorreto >= alternativas.size()) {
            throw new IllegalArgumentException("O índice da alternativa correta está fora do intervalo");
        }
        if (enunciado == null || enunciado.isBlank()) {
            throw new IllegalArgumentException("O enunciado não pode estar vazio");
        }
        this.enunciado = enunciado;
        this.alternativas = List.copyOf(alternativas);
        this.indiceCorreto = indiceCorreto;
    }

    public List<String> getAlternativas() {
        return alternativas;
    }

    public String getEnunciado() {
        return enunciado;
    }

    public int getIndiceCorreto() {
        return indiceCorreto;
    }
}
