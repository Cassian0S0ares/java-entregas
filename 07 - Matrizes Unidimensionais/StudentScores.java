import java.util.Scanner;

// Exemplo do deck: lê 10 notas numa matriz, exibe com for-each e calcula a média.
public class StudentScores {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] notas = new double[10];
        for (int i = 0; i < notas.length; i++) {
            System.out.print("Digite a nota " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();
        }

        double soma = 0;
        System.out.println("Notas:");
        for (double nota : notas) {
            System.out.println(nota);
            soma += nota;
        }
        System.out.println("Média: " + soma / notas.length);
        scanner.close();
    }
}
