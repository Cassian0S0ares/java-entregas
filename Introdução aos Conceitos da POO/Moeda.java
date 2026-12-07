public class Moeda {
    private double diametro;
    private double espessura;
    private double valor;
    private String material;

    public Moeda(double diametro, double espessura, double valor, String material) {
        this.diametro = diametro;
        this.espessura = espessura;
        this.valor = valor;
        this.material = material;
    }

    public double getDiametro() {
        return diametro;
    }

    public double getValor() {
        return valor;
    }

    public void exibirDados() {
        System.out.println("Moeda de R$ " + valor + " | diâmetro " + diametro + " mm | espessura "
                + espessura + " mm | " + material);
    }

    public static void main(String[] args) {
        Moeda[] moedas = {
            new Moeda(20.0, 2.23, 0.10, "aço revestido de bronze"),
            new Moeda(27.0, 2.85, 1.00, "aço inox e bronze"),
            new Moeda(20.0, 2.23, 0.10, "aço revestido de bronze")
        };
        double total = 0;
        for (Moeda moeda : moedas) {
            moeda.exibirDados();
            total += moeda.getValor();
        }
        System.out.printf("Recibo: %d moedas, total R$ %.2f%n", moedas.length, total);
    }
}
