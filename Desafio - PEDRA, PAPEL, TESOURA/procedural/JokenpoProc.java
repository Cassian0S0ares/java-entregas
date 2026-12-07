import java.util.Random;
import java.util.Scanner;

public class JokenpoProc {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        String[] opcoes = {"pedra", "papel", "tesoura"};

        System.out.print("Escolha pedra, papel ou tesoura: ");
        String jogador = scanner.nextLine().trim().toLowerCase();

        if (!jogador.equals("pedra") && !jogador.equals("papel") && !jogador.equals("tesoura")) {
            System.out.println("Jogada inválida!");
            scanner.close();
            return;
        }

        String computador = opcoes[random.nextInt(3)];
        System.out.println("Computador escolheu: " + computador);

        if (jogador.equals(computador)) {
            System.out.println("Empate!");
        } else if ((jogador.equals("pedra") && computador.equals("tesoura"))
                || (jogador.equals("papel") && computador.equals("pedra"))
                || (jogador.equals("tesoura") && computador.equals("papel"))) {
            System.out.println("Parabéns! Você ganhou!");
        } else {
            System.out.println("Perdeu! Tente novamente.");
        }
        scanner.close();
    }
}
