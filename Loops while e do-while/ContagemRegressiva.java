public class ContagemRegressiva {
    public static void main(String[] args) {
        int i = 10;
        while (i >= 0) {
            System.out.println(i);
            i--;
        }

        int j = -1;
        while (j >= 0) {
            System.out.println("Nunca aparece");
        }

        int k = -1;
        do {
            System.out.println("do-while executou uma vez com k = " + k);
        } while (k >= 0);
    }
}
