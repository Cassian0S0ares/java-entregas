public class ComparandoStrings {
    public static void main(String[] args) {
        int a = 5;
        int b = 5;
        System.out.println("a == b: " + (a == b));
        System.out.println("a != b: " + (a != b));
        System.out.println("a < b: " + (a < b));
        System.out.println("a <= b: " + (a <= b));
        System.out.println("a > b: " + (a > b));
        System.out.println("a >= b: " + (a >= b));

        String nome1 = "Java";
        String nome2 = new String("Java");
        String nome3 = "JAVA";

        System.out.println("nome1 == nome2: " + (nome1 == nome2));
        System.out.println("nome1.equals(nome2): " + nome1.equals(nome2));
        System.out.println("nome1.equals(nome3): " + nome1.equals(nome3));
        System.out.println("nome1.equalsIgnoreCase(nome3): " + nome1.equalsIgnoreCase(nome3));
    }
}
