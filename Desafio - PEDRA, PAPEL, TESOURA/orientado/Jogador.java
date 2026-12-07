public class Jogador {
    private String nome;
    private Jogada jogada;

    public Jogador(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public Jogada getJogada() {
        return jogada;
    }

    public void escolher(Jogada jogada) {
        this.jogada = jogada;
    }
}
