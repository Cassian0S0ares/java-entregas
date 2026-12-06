import java.util.Scanner;

public class NotaComLouvor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a nota final: ");
        int nota = scanner.nextInt();

        boolean comLouvor = nota > 88;
        System.out.println("nota > 88: " + comLouvor);

        if (comLouvor) {
            System.out.println("Formou-se com louvor!");
        }

        scanner.close();
    }
}
