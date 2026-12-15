package dev.nicolas.memora.domain;

import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class MaterialTest {

    private final Instant agora = Instant.parse("2026-12-14T12:00:00Z");

    @Test
    void aceitaMaterialValido() {
        Material material = new Material("aula.pdf", "conteúdo", agora);

        assertThat(material.getTexto()).isEqualTo("conteúdo");
    }

    @Test
    void naoPermiteTextoVazio() {
        assertThatThrownBy(() -> new Material("aula.pdf", "   ", agora)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void naoPermiteNomeDeArquivoVazio() {
        assertThatThrownBy(() -> new Material("  ", "conteúdo", agora)).isInstanceOf(IllegalArgumentException.class);
    }

}
