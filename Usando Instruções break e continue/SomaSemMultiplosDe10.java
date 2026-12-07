public class SomaSemMultiplosDe10 {
    public static void main(String[] args) {
        int soma = 0;
        int i = 0;
        while (i < 99) {
            i++;
            if (i % 10 == 0) {
                continue;
            }
            soma += i;
        }
        System.out.println("Soma de 1 a 99 sem os múltiplos de 10: " + soma);
    }
}
