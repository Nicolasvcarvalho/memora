package dev.nicolas.memora.domain;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.time.Instant;
import java.util.List;

public class RespostaTest {

    private final Questao questao = new Questao("Enunciado", List.of("a", "b", "c"), 1);
    private final Instant agora = Instant.parse("2026-12-14T12:00:00Z");

    @Test
    void marcarComoCorretaQuandoEscolherAAlternativaCerta() {
        Resposta resposta = new Resposta(questao, 1, agora);

        assertThat(resposta.isCorreta()).isTrue();
    }

    @Test
    void marcaComoErradaQuandoEscolheOutraAlternativa() {
        Resposta resposta = new Resposta(questao, 0, agora);

        assertThat(resposta.isCorreta()).isFalse();
    }

    @Test
    void naoPermiteAlternativaForaDoIntervalo() {
        assertThatThrownBy(() -> new Resposta(questao, 3, agora)).isInstanceOf(IllegalArgumentException.class);
    }
}
