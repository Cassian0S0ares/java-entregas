import java.util.Random;
import java.util.Scanner;

public class Loteria {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rnd = new Random();

        System.out.print("Digite um número de 1 a 10: ");
        int palpite = scanner.nextInt();

        int sorteado = rnd.nextInt(10) + 1;
        System.out.println("Número sorteado: " + sorteado);

        if (palpite == sorteado) {
            System.out.println("Você ganhou!");
        } else {
            System.out.println("Não foi dessa vez.");
        }

        scanner.close();
    }
}
