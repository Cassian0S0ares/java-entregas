public class Parsing01 {

    public static void main(String[] args) {
        // Parte 1: Strings a serem convertidas
        String shirtPrice = "15";
        String taxRate = "0.05";
        String gibberish = "887ds7nds87dsfs";

        // Parte 2: converter as Strings para números
        int price = Integer.parseInt(shirtPrice);
        double rate = Double.parseDouble(taxRate);

        // Parte 3: calcular o preço com imposto
        double tax = price * rate;
        double total = price + tax;
        System.out.println("Preço da camisa: " + price);
        System.out.println("Taxa de imposto: " + rate);
        System.out.println("Imposto: " + tax);
        System.out.println("Total: " + total);

        // Parte 4: tentar converter uma String não numérica
        try {
            int invalido = Integer.parseInt(gibberish);
            System.out.println(invalido);
        } catch (NumberFormatException e) {
            System.out.println("Não foi possível converter \"" + gibberish + "\": " + e.getMessage());
        }
    }
}
