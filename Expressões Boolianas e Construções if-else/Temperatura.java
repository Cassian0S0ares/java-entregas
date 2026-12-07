import java.util.Scanner;

public class Temperatura {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a temperatura em Fahrenheit: ");
        int temperatura = scanner.nextInt();

        if (temperatura <= 32) {
            System.out.println("Vai NEVAR");
        } else {
            System.out.println("Vai CHOVER");
        }

        scanner.close();
    }
}
