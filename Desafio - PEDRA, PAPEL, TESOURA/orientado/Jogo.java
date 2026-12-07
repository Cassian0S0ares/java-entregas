import java.util.Scanner;

public class Jogo {
    public static String resultado(Jogada jogador, Jogada computador) {
        if (jogador == computador) {
            return "Empate!";
        }
        return jogador.venceDe(computador) ? "Parabéns! Você ganhou!" : "Perdeu! Tente novamente.";
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Seu nome: ");
        Jogador jogador = new Jogador(scanner.nextLine());
        Computador computador = new Computador();

        while (jogador.getJogada() == null) {
            System.out.print("Escolha pedra, papel ou tesoura: ");
            try {
                jogador.escolher(Jogada.deTexto(scanner.nextLine()));
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        computador.escolherAleatorio();
        System.out.println(jogador.getNome() + " escolheu: " + jogador.getJogada().getDescricao());
        System.out.println("Computador escolheu: " + computador.getJogada().getDescricao());
        System.out.println(resultado(jogador.getJogada(), computador.getJogada()));
        scanner.close();
    }
}
