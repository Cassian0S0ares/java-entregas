import java.util.Scanner;

public class SomaAteMenosUm {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int soma = 0;
        System.out.print("Digite um número (-1 para sair): ");
        int numero = scanner.nextInt();
        while (numero != -1) {
            soma += numero;
            System.out.print("Digite um número (-1 para sair): ");
            numero = scanner.nextInt();
        }
        System.out.println("Soma: " + soma);
        scanner.close();
    }
}
