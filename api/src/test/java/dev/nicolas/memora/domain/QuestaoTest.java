package dev.nicolas.memora.domain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class QuestaoTest {

    @Test
    void aceitaQuestaoValida() {
        Questao questao = new Questao("Qual é a 1NF?", List.of("a", "b", "c"), 1);
        
        assertThat(questao.getAlternativas()).hasSize(3);
        assertThat(questao.getIndiceCorreto()).isEqualTo(1);
    }

    @Test
    void naoPermiteMenosDeDuasAlternativas() {
        assertThatThrownBy(() -> new Questao("Enunciado", List.of("a"), 0)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void naoPermiteMaisDeCincoAlternativas() {
        assertThatThrownBy(() -> new Questao("Enunciado", List.of("a", "b", "c", "d", "e", "f"), 0))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void naoPermiteAlternativaVazia() {
        assertThatThrownBy(() -> new Questao("Enunciado", List.of("a", " "), 0)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void naoPermiteIndiceCorretoForaDoIntervalo() {
        assertThatThrownBy(() -> new Questao("Enunciado", List.of("a", "b"), 2)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void naoPermiteEnunciadoVazio() {
        assertThatThrownBy(() -> new Questao("  ", List.of("a", "b"), 1)).isInstanceOf(IllegalArgumentException.class);
    }
}
