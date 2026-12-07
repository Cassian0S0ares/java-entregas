import java.util.InputMismatchException;
import java.util.Scanner;

public class DivisaoComTryCatch {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Digite o valor de b: ");
            int b = scanner.nextInt();
            System.out.print("Digite o valor de c: ");
            int c = scanner.nextInt();

            if (b - c == 0) {
                System.out.println("Com if: b - c é zero, não dá para dividir.");
            }

            int resultado = 10 / (b - c);
            System.out.println("10 / (b - c) = " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("Erro de divisão: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Erro: digite apenas números inteiros.");
        }

        System.out.println("O programa continuou depois do try/catch.");
        scanner.close();
    }
}
