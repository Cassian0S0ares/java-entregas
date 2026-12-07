import java.util.Random;

public class Moeda {
    private final Random random = new Random();

    public Lado lancar() {
        return random.nextBoolean() ? Lado.CARA : Lado.COROA;
    }
}
