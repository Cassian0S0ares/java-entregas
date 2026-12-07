import java.util.Random;

public class Computador extends Jogador {
    private Random random = new Random();

    public Computador() {
        super("Computador");
    }

    public void escolherAleatorio() {
        escolher(Jogada.values()[random.nextInt(3)]);
    }
}
