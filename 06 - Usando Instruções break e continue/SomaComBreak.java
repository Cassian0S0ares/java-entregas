import java.util.Scanner;

// Exemplo do deck: lê até 10 números e soma; se digitar 999, encerra com break sem somar.
public class SomaComBreak {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int soma = 0;
        for (int i = 1; i <= 10; i++) {
            System.out.print("Digite o número " + i + " (999 para sair): ");
            int numero = scanner.nextInt();
            if (numero == 999) {
                break; // sai do loop
            }
            soma += numero;
        }
        System.out.println("Soma: " + soma);
        scanner.close();
    }
}
