import java.util.Scanner;

public class SerieEscolar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite a série (9 a 12): ");
        int serie = scanner.nextInt();
        switch (serie) {
            case 9:
                System.out.println("Calouro (1º ano)");
                break;
            case 10:
                System.out.println("Segundanista (2º ano)");
                break;
            case 11:
                System.out.println("Terceiranista (3º ano)");
                break;
            case 12:
                System.out.println("Formando (4º ano)");
                break;
            default:
                System.out.println("Série inválida");
        }
        scanner.close();
    }
}
