import java.util.Scanner;

public class DiasDoMes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o mês (1 a 12): ");
        int mes = scanner.nextInt();
        int dias;
        switch (mes) {
            case 2:
                dias = 28;
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                dias = 30; // fall-through: vários cases caem no mesmo bloco
                break;
            default:
                dias = 31;
        }
        if (mes < 1 || mes > 12) {
            System.out.println("Mês inválido");
        } else {
            System.out.println("O mês " + mes + " tem " + dias + " dias");
        }
        scanner.close();
    }
}
