public class ExecucaoCondicional {
    public static void main(String[] args) {
        int nota = 90;
        int faltas = 0;
        boolean fezMonitoria = false;

        if (nota >= 88 && faltas == 0) {
            System.out.println("Ganhou bolsa");
        }

        if (nota >= 70 || faltas < 5) {
            System.out.println("Aprovado");
        }

        if (!fezMonitoria && faltas < 3) {
            System.out.println("Pode fazer monitoria");
        }

        int x = 0;
        int y = 10;
        if (x != 0 && (y / x) > 2) {
            System.out.println("y / x maior que 2");
        } else {
            System.out.println("Curto-circuito evitou a divisão por zero");
        }

        int numeroDeGols = 1;
        System.out.println("Fez " + numeroDeGols + " " + (numeroDeGols == 1 ? "gol" : "gols"));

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
