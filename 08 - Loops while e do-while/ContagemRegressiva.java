public class ContagemRegressiva {
    public static void main(String[] args) {
        // while: testa antes, então pode nunca executar
        int i = 10;
        while (i >= 0) {
            System.out.println(i);
            i--; // trocar por i++ deixaria o loop infinito
        }

        // Loop que nunca executa: a condição já começa falsa
        int j = -1;
        while (j >= 0) {
            System.out.println("Nunca aparece");
        }

        // do-while: testa depois, então executa pelo menos uma vez
        int k = -1;
        do {
            System.out.println("do-while executou uma vez com k = " + k);
        } while (k >= 0);
    }
}
