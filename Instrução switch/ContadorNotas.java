import java.util.Scanner;

public class ContadorNotas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int contA = 0, contB = 0, contC = 0, outras = 0;
        System.out.print("Quantas notas? ");
        int total = scanner.nextInt();
        for (int i = 1; i <= total; i++) {
            System.out.print("Nota " + i + " (A, B ou C): ");
            char nota = Character.toUpperCase(scanner.next().charAt(0));
            switch (nota) {
                case 'A':
                    contA++;
                    break;
                case 'B':
                    contB++;
                    break;
                case 'C':
                    contC++;
                    break;
                default:
                    outras++;
            }
        }
        System.out.println("A: " + contA);
        System.out.println("B: " + contB);
        System.out.println("C: " + contC);
        System.out.println("Inválidas: " + outras);
        scanner.close();
    }
}
