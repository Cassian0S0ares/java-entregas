public class Calculator4 {
    public double tax = 0.05;
    public double tip = 0.15;

    // Parte 2: valores das refeicoes que serao divididas entre os demais
    public double person8Price = 0;
    public double alexPrice = 0;
    public int payingGuests = 1;

    // Parte 1: retorna o total (com imposto e gorjeta) de uma pessoa
    public double findTotal(double price, String name) {
        boolean presente = person8Price + alexPrice > 0;
        if (presente && (name.equals("Person8") || name.equals("Alex"))) {
            System.out.println(name + ": $0.0");
            return 0;
        }
        double total = price * (1 + tax + tip);
        double share = (person8Price + alexPrice) * (1 + tax + tip) / payingGuests;
        total += share;
        System.out.println(name + ": $" + total);
        return total;
    }
}
