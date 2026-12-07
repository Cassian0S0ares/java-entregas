import java.util.Scanner;

public class AreaDoCirculo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Insira o raio: ");
        double raio = scanner.nextDouble();

        double area = Math.PI * raio * raio;
        double areaCom314 = 3.14 * raio * raio;

        System.out.println("A área do círculo é: " + area);
        System.out.println("Usando 3.14 no lugar de Math.PI: " + areaCom314);
        System.out.println("Diferença: " + Math.abs(area - areaCom314));

        scanner.close();
    }
}
