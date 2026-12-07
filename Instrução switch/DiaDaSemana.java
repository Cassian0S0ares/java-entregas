import java.util.Scanner;

public class DiaDaSemana {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o dia da semana: ");
        String dia = scanner.next().toLowerCase();
        switch (dia) {
            case "sabado":
            case "sábado":
            case "domingo":
                System.out.println("Fim de semana");
                break;
            case "segunda":
            case "terca":
            case "terça":
            case "quarta":
            case "quinta":
            case "sexta":
                System.out.println("Dia útil");
                break;
            default:
                System.out.println("Dia inválido");
        }
        scanner.close();
    }
}
