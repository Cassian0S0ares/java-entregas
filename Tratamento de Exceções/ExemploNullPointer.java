public class ExemploNullPointer {
    public static void main(String[] args) {
        String nome = null;

        try {
            System.out.println("Tamanho do nome: " + nome.length());
        } catch (NullPointerException e) {
            System.out.println("Erro: a variável nome está nula.");
        }

        nome = "Cassiano";
        System.out.println("Tamanho do nome: " + nome.length());
    }
}
