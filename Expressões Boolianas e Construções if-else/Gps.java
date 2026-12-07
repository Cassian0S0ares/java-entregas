import java.util.Scanner;

public class Gps {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Para onde virar (esquerda, frente ou direita)? ");
        String direcao = scanner.nextLine().trim();

        if (direcao.equalsIgnoreCase("esquerda")) {
            System.out.println("Você chegou ao museu");
        } else if (direcao.equalsIgnoreCase("frente")) {
            System.out.println("Você chegou ao ginásio");
        } else if (direcao.equalsIgnoreCase("direita")) {
            System.out.println("Você chegou ao restaurante");
        } else {
            System.out.println("Direção inválida");
        }

        scanner.close();
    }
}
