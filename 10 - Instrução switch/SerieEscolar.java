import java.util.Scanner;

public class SerieEscolar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite a série (9 a 12): ");
        int serie = scanner.nextInt();
        switch (serie) {
            case 9:
                System.out.println("Freshman");
                break;
            case 10:
                System.out.println("Sophomore");
                break;
            case 11:
                System.out.println("Junior");
                break;
            case 12:
                System.out.println("Senior");
                break;
            default:
                System.out.println("Série inválida");
        }
        scanner.close();
    }
}
