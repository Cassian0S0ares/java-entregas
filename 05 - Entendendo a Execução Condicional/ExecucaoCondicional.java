public class ExecucaoCondicional {
    public static void main(String[] args) {
        int nota = 90;
        int faltas = 0;
        boolean fezMonitoria = false;

        // E: as duas condições precisam ser verdadeiras
        if (nota >= 88 && faltas == 0) {
            System.out.println("Ganhou bolsa");
        }

        // OU: basta uma condição verdadeira
        if (nota >= 70 || faltas < 5) {
            System.out.println("Aprovado");
        }

        // NÃO: inverte o valor booleano
        if (!fezMonitoria && faltas < 3) {
            System.out.println("Pode fazer monitoria");
        }

        // Curto-circuito: se x == 0, (y / x) nem é avaliado e não dá divisão por zero
        int x = 0;
        int y = 10;
        if (x != 0 && (y / x) > 2) {
            System.out.println("y / x maior que 2");
        } else {
            System.out.println("Curto-circuito evitou a divisão por zero");
        }

        // Operador ternário
        int numeroDeGols = 1;
        System.out.println("Fez " + numeroDeGols + " " + (numeroDeGols == 1 ? "gol" : "gols"));

        // if encadeado (else if): faixas de imposto
        double renda = 20000;
        double imposto;
        if (renda <= 15000) {
            imposto = 0;
        } else if (renda <= 25000) {
            imposto = renda * 0.05;
        } else {
            imposto = renda * 0.10;
        }
        System.out.println("Imposto: " + imposto);

        // if aninhado: desconto depende do tipo e do tamanho da TV
        String tipoTv = "LED";
        int tamanho = 14;
        int descontoPercentual;
        if (tipoTv.equals("LED")) {
            if (tamanho == 14) {
                descontoPercentual = 10;
            } else {
                descontoPercentual = 5;
            }
        } else {
            descontoPercentual = 0;
        }
        System.out.println("Desconto: " + descontoPercentual + "%");
    }
}
