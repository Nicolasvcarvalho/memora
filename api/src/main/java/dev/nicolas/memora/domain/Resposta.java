package dev.nicolas.memora.domain;

import java.time.Instant;

public class Resposta {

    private final int alternativaEscolhida;
    private final boolean correta;
    private final Instant respondidaEm;

    public Resposta(Questao questao, int alternativaEscolhida, Instant respondidaEm) {
        if (alternativaEscolhida < 0 || alternativaEscolhida >= questao.getAlternativas().size()) {
            throw new IllegalArgumentException("A alternativa escolhida está fora do intervalo");
        }
        this.alternativaEscolhida = alternativaEscolhida;
        this.correta = questao.getIndiceCorreto() == alternativaEscolhida;
        this.respondidaEm = respondidaEm;
    }

    public int getAlternativaEscolhida() {
        return alternativaEscolhida;
    }

    public boolean isCorreta() {
        return correta;
    }

    public Instant getRespondidaEm() {
        return respondidaEm;
    }
}
