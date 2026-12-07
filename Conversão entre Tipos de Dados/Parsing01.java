public class Parsing01 {

    public static void main(String[] args) {
        String shirtPrice = "15";
        String taxRate = "0.05";
        String gibberish = "887ds7nds87dsfs";

        int price = Integer.parseInt(shirtPrice);
        double rate = Double.parseDouble(taxRate);

        double tax = price * rate;
        double total = price + tax;
        System.out.println("Preço da camisa: " + price);
        System.out.println("Taxa de imposto: " + rate);
        System.out.println("Imposto: " + tax);
        System.out.println("Total: " + total);

        try {
            int invalido = Integer.parseInt(gibberish);
            System.out.println(invalido);
        } catch (NumberFormatException e) {
            System.out.println("Não foi possível converter \"" + gibberish + "\": " + e.getMessage());
        }
    }
}
