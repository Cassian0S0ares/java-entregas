import java.util.ArrayList;

public class ArrayListComWrapper {
    public static void main(String[] args) {
        ArrayList<Integer> numeros = new ArrayList<>();

        numeros.add(10);
        numeros.add(20);
        numeros.add(Integer.valueOf(30));

        int soma = 0;
        for (int numero : numeros) {
            soma += numero;
        }

        int primeiro = numeros.get(0);
        System.out.println("Números: " + numeros);
        System.out.println("Primeiro: " + primeiro);
        System.out.println("Soma: " + soma);
    }
}
