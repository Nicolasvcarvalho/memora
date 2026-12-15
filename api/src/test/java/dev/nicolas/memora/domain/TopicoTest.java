package dev.nicolas.memora.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

public class TopicoTest {

    @Test
    void naoPermiteNomeVazio() {
        assertThatThrownBy(() -> new Topico("  ")).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void normalizaNomeParaMinusculasSemEspacosExtras() {
        Topico topico = new Topico("  Formas   Normais  ");
        assertThat(topico.getNome()).isEqualTo("formas normais");
    }

}
