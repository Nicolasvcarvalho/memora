package dev.nicolas.memora.domain;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

public class AlunoTest {

    @Test
    void naoPermiteNomeVazio() {
        assertThatThrownBy(() -> new Aluno("  ")).isInstanceOf(IllegalArgumentException.class);
    }

    
}

