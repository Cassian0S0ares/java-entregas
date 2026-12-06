public class Variables02 {

    public static void main(String[] args) {
        // Etapa 1: declarar e imprimir -> "puppy"
        // Etapa 2: trocar o valor inicial para "kitty" -> "kitty"
        String x = "kitty";
        System.out.println(x);

        // Etapa 3: reatribuir depois do primeiro println -> "bunny"
        // O programa é lido linha por linha: o primeiro println já mostrou "kitty"
        x = "bunny";
        System.out.println(x);
    }
}
