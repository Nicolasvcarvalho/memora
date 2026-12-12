package dev.nicolas.memora.domain;

public class Topico {

    private final String nome;

    public Topico(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do tópico não pode ser vazio.");
        }
        this.nome = nome.trim().replaceAll("\\s+", " ").toLowerCase();
    }

    public String getNome() {
        return nome;
    }

}
