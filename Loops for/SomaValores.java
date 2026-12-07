import java.util.Scanner;

public class SomaValores {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int soma = 0;
        for (int i = 1; i <= 100; i++) {
            System.out.print("Digite o valor " + i + ": ");
            soma += scanner.nextInt();
        }
        System.out.println("Soma: " + soma);
        scanner.close();
    }
}
