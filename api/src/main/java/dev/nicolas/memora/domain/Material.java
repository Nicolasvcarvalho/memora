package dev.nicolas.memora.domain;

import java.time.Instant;

public class Material {

    private final String nomeArquivo;
    private final String texto;
    private final Instant enviadoEm;

    public Material(String nomeArquivo, String texto, Instant enviadoEm) {
        if (nomeArquivo == null || nomeArquivo.isBlank()) {
            throw new IllegalArgumentException("O nome do arquivo não pode ser vazio");
        }
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException("O texto do material não pode ser vazio");
        }
        this.nomeArquivo = nomeArquivo;
        this.texto = texto;
        this.enviadoEm = enviadoEm;
    }

    public Instant getEnviadoEm() {
        return enviadoEm;
    }

    public String getNomeArquivo() {
        return nomeArquivo;
    }

    public String getTexto() {
        return texto;
    }
}
