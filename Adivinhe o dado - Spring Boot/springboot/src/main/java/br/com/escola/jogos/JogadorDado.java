package br.com.escola.jogos;

public class JogadorDado {
    private String nome;
    private int palpite;

    public JogadorDado(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public int getPalpite() {
        return palpite;
    }

    public void setPalpite(int palpite) {
        this.palpite = palpite;
    }
}
