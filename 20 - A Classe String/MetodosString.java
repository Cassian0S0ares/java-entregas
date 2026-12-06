public class MetodosString {
    public static void main(String[] args) {
        System.out.println("\"Maria.S\".length() = " + "Maria.S".length());

        String telefone = "011-543-2345";
        int primeiroHifen = telefone.indexOf('-');
        int segundoHifen = telefone.indexOf('-', primeiroHifen + 1);
        System.out.println("Hífens nos índices " + primeiroHifen + " e " + segundoHifen);

        String nome = "Susana";
        System.out.println("charAt(0) = " + nome.charAt(0) + ", charAt(3) = " + nome.charAt(3));

        String frase = "Olá, Mundo!";
        System.out.println("substring(0, 3) = " + frase.substring(0, 3));
        System.out.println("substring(5, 9) = " + frase.substring(5, 9));
        System.out.println("substring(5) = " + frase.substring(5));

        String banana = "banana";
        System.out.println("replace('a', 'o') = " + banana.replace('a', 'o'));
        System.out.println("replaceFirst(\"an\", \"AN\") = " + banana.replaceFirst("an", "AN"));

        String s = "João";
        s.concat(" Silva");
        System.out.println("Sem reatribuir: " + s);
        s = s.concat(" Silva");
        System.out.println("Reatribuindo: " + s);

        System.out.println("Total: " + 17 + 17);
        System.out.println("Total: " + (17 + 17));

        System.out.println("\"bola\".compareTo(\"bolo\") = " + "bola".compareTo("bolo"));
        System.out.println("\"bolo\".compareTo(\"bolo\") = " + "bolo".compareTo("bolo"));
        System.out.println("\"computador\".compareTo(\"comparação\") = " + "computador".compareTo("comparação"));
    }
}
