public class ExemplosMetodos {
    public double tip = 0.15;

    public void printTip() {
        System.out.println("Gorjeta: " + tip);
    }

    public void calculate(int x, double y) {
        System.out.println("calculate(" + x + ", " + y + ") = " + x / y);
    }

    public static boolean isGreater(int x, int y) {
        return x > y;
    }

    public static int sum(int x, int y) {
        return x + y;
    }

    public static void main(String[] args) {
        ExemplosMetodos calc = new ExemplosMetodos();
        calc.printTip();
        calc.tip = 0.10;
        calc.printTip();

        calc.calculate(3, 2.0);

        int resultado = sum(1, 2);
        System.out.println("sum(1, 2) = " + resultado);
        System.out.println("isGreater(5, 3) = " + isGreater(5, 3));
    }
}
