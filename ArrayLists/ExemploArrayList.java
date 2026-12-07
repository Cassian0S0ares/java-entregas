import java.util.ArrayList;

public class ExemploArrayList {
    public static void main(String[] args) {
        ArrayList<String> nomes = new ArrayList<>();

        nomes.add("Ana");
        nomes.add("Bruno");
        nomes.add("Carla");
        System.out.println("Lista: " + nomes);

        nomes.add(1, "Diego");
        System.out.println("Depois de add(1, \"Diego\"): " + nomes);

        System.out.println("get(2): " + nomes.get(2));
        System.out.println("indexOf(\"Carla\"): " + nomes.indexOf("Carla"));

        nomes.set(0, "Amanda");
        System.out.println("Depois de set(0, \"Amanda\"): " + nomes);

        nomes.remove(1);
        System.out.println("Depois de remove(1): " + nomes);
        System.out.println("Tamanho: " + nomes.size());

        nomes.clear();
        System.out.println("Depois de clear(): " + nomes + " tamanho " + nomes.size());
    }
}
