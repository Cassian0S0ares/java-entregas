import java.util.Scanner;

public class SerieEscolarIfElse {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite a série (9 a 12): ");
        int serie = scanner.nextInt();
        if (serie == 9) {
            System.out.println("Calouro (1º ano)");
        } else if (serie == 10) {
            System.out.println("Segundanista (2º ano)");
        } else if (serie == 11) {
            System.out.println("Terceiranista (3º ano)");
        } else if (serie == 12) {
            System.out.println("Formando (4º ano)");
        } else {
            System.out.println("Série inválida");
        }
        scanner.close();
    }
}
