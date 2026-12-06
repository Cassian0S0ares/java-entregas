public class MetodosString {
    public static void main(String[] args) {
        // length(): índices vão de 0 até length() - 1
        System.out.println("\"Mike.W\".length() = " + "Mike.W".length()); // 6

        // indexOf(char) e indexOf(char, início)
        String telefone = "404-543-2345";
        int primeiroHifen = telefone.indexOf('-');
        int segundoHifen = telefone.indexOf('-', primeiroHifen + 1);
        System.out.println("Hífens nos índices " + primeiroHifen + " e " + segundoHifen); // 3 e 7

        // charAt(int)
        String nome = "Susan";
        System.out.println("charAt(0) = " + nome.charAt(0) + ", charAt(3) = " + nome.charAt(3)); // S, a

        // substring(início) e substring(início, fim) - o fim não entra
        String frase = "Hello, World!";
        System.out.println(frase.substring(0, 5));  // Hello
        System.out.println(frase.substring(7, 11)); // Worl
        System.out.println(frase.substring(7));     // World!

        // replace troca todas as ocorrências; replaceFirst só a primeira
        String banana = "banana";
        System.out.println(banana.replace('a', 'o'));        // bonono
        System.out.println(banana.replaceFirst("an", "AN")); // bANana

        // Strings são imutáveis: concat() devolve uma nova String, é preciso reatribuir
        String s = "Fred";
        s.concat(" Smith");
        System.out.println(s); // Fred
        s = s.concat(" Smith");
        System.out.println(s); // Fred Smith

        // Concatenação com +: a ordem importa
        System.out.println("Total: " + 17 + 17);   // Total: 1717
        System.out.println("Total: " + (17 + 17)); // Total: 34

        // compareTo(): negativo, zero ou positivo (ordem lexicográfica)
        System.out.println("cab".compareTo("car"));             // negativo
        System.out.println("car".compareTo("car"));             // 0
        System.out.println("computer".compareTo("comparison")); // positivo
    }
}
