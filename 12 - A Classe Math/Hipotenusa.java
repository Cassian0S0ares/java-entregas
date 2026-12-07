import java.util.Scanner;

public class Hipotenusa {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o cateto a: ");
        double a = scanner.nextDouble();
        System.out.print("Digite o cateto b: ");
        double b = scanner.nextDouble();

        double hipotenusa = Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));
        System.out.println("Hipotenusa: " + hipotenusa);
        System.out.println("Arredondada: " + Math.round(hipotenusa));
        System.out.println("Maior cateto: " + Math.max(a, b));

        scanner.close();
    }
}
