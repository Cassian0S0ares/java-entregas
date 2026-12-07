public class CalculatorTest4 {
    public static void main(String[] args) {
        String[] names = {"Pessoa1", "Pessoa2", "Pessoa3", "Pessoa4",
                          "Pessoa5", "Pessoa6", "Pessoa7", "Pessoa8", "Alex"};
        double[] prices = {10, 12, 9, 8, 7, 15, 11, 30, 20};

        Calculator4 calc = new Calculator4();
        double mesa = 0;
        System.out.println("Parte 1:");
        for (int i = 0; i < names.length; i++) {
            mesa += calc.findTotal(prices[i], names[i]);
        }
        System.out.println("Total da mesa: R$ " + mesa);

        calc.person8Price = prices[7];
        calc.alexPrice = prices[8];
        calc.payingGuests = names.length - 2;
        double mesa2 = 0;
        System.out.println("\nParte 2:");
        for (int i = 0; i < names.length; i++) {
            mesa2 += calc.findTotal(prices[i], names[i]);
        }
        System.out.println("Total da mesa: R$ " + mesa2);
    }
}
