public class CalculatorTest4 {
    public static void main(String[] args) {
        String[] names = {"Person1", "Person2", "Person3", "Person4",
                          "Person5", "Person6", "Person7", "Person8", "Alex"};
        double[] prices = {10, 12, 9, 8, 7, 15, 11, 30, 20};

        // Parte 1: total da mesa inteira
        Calculator4 calc = new Calculator4();
        double mesa = 0;
        System.out.println("Parte 1:");
        for (int i = 0; i < names.length; i++) {
            mesa += calc.findTotal(prices[i], names[i]);
        }
        System.out.println("Total da mesa: $" + mesa);

        // Parte 2: Person8 e Alex nao pagam; os outros dividem
        calc.person8Price = prices[7];
        calc.alexPrice = prices[8];
        calc.payingGuests = names.length - 2;
        double mesa2 = 0;
        System.out.println("\nParte 2:");
        for (int i = 0; i < names.length; i++) {
            mesa2 += calc.findTotal(prices[i], names[i]);
        }
        System.out.println("Total da mesa: $" + mesa2);
    }
}
