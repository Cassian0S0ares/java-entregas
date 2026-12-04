// Exercício "Colocando tudo junto": soma de 1 a 99 com while e continue,
// ignorando os múltiplos de 10.
public class SomaSemMultiplosDe10 {
    public static void main(String[] args) {
        int soma = 0;
        int i = 0;
        while (i < 99) {
            i++;
            if (i % 10 == 0) {
                continue; // pula 10, 20, 30... sem somar
            }
            soma += i;
        }
        System.out.println("Soma de 1 a 99 sem os múltiplos de 10: " + soma);
    }
}
