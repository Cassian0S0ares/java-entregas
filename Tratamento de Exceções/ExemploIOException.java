import java.io.File;
import java.io.IOException;

public class ExemploIOException {
    public static void main(String[] args) {
        File arquivo = new File("pasta_que_nao_existe/teste.txt");

        try {
            arquivo.createNewFile();
            System.out.println("Arquivo criado.");
        } catch (IOException e) {
            System.out.println("Erro ao criar o arquivo: " + e.getMessage());
        }
    }
}
