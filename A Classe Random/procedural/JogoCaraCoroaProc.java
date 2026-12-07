import java.util.Random;
import java.util.Scanner;

public class JogoCaraCoroaProc {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Escolha cara ou coroa: ");
        String palpite = scanner.nextLine().trim().toLowerCase();

        if (!palpite.equals("cara") && !palpite.equals("coroa")) {
            System.out.println("Palpite inválido!");
            scanner.close();
            return;
        }

        String resultado = random.nextInt(2) == 0 ? "cara" : "coroa";
        System.out.println("Deu: " + resultado);

        if (palpite.equals(resultado)) {
            System.out.println("Parabéns! Você ganhou");
        } else {
            System.out.println("Perdeu! Tente novamente.");
        }

        scanner.close();
    }
}
