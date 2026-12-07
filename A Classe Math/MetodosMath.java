public class MetodosMath {
    public static void main(String[] args) {
        System.out.println("abs(-7.5) = " + Math.abs(-7.5));
        System.out.println("ceil(4.1) = " + Math.ceil(4.1));
        System.out.println("floor(4.9) = " + Math.floor(4.9));
        System.out.println("round(4.5) = " + Math.round(4.5));
        System.out.println("max(8, 3) = " + Math.max(8, 3));
        System.out.println("min(8, 3) = " + Math.min(8, 3));
        System.out.println("pow(2, 10) = " + Math.pow(2, 10));
        System.out.println("sqrt(121.0) = " + Math.sqrt(121.0));
        System.out.println("log(Math.E) = " + Math.log(Math.E));
        System.out.println("log10(1000) = " + Math.log10(1000));
        System.out.println("sin(PI / 2) = " + Math.sin(Math.PI / 2));
        System.out.println("cos(0) = " + Math.cos(0));
        System.out.println("random() = " + Math.random());

        double raiz = Math.sqrt(121.0);
        System.out.println("Raiz quadrada guardada na variável: " + raiz);

        double resultado = Math.min(3, 7) + Math.abs(-50);
        System.out.println("O resultado é " + resultado);

        System.out.println("Math.PI = " + Math.PI);
        System.out.println("Math.E = " + Math.E);
    }
}
