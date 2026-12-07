package br.com.escola.jogos;

public enum Jogada {
    PEDRA("pedra"), PAPEL("papel"), TESOURA("tesoura");

    private final String descricao;

    Jogada(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    public boolean venceDe(Jogada outra) {
        return (this == PEDRA && outra == TESOURA)
                || (this == PAPEL && outra == PEDRA)
                || (this == TESOURA && outra == PAPEL);
    }

    public static Jogada deTexto(String texto) {
        for (Jogada j : values()) {
            if (j.descricao.equalsIgnoreCase(texto.trim())) {
                return j;
            }
        }
        throw new IllegalArgumentException("Jogada inválida: " + texto);
    }
}
