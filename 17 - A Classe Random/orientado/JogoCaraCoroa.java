import java.util.Scanner;

public class JogoCaraCoroa {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Moeda moeda = new Moeda();
        Jogador jogador = new Jogador();

        while (true) {
            System.out.print("Escolha cara ou coroa: ");
            try {
                jogador.fazerPalpite(Lado.deTexto(scanner.nextLine()));
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage() + ". Digite cara ou coroa.");
            }
        }

        Lado resultado = moeda.lancar();
        System.out.println("Deu: " + resultado.getDescricao());

        if (jogador.acertou(resultado)) {
            System.out.println("Parabéns! Acertou!");
        } else {
            System.out.println("Errou! Tente novamente");
        }

        scanner.close();
    }
}
