import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class PercorrendoArrayList {
    public static void main(String[] args) {
        ArrayList<String> frutas = new ArrayList<>();
        frutas.add("maçã");
        frutas.add("banana");
        frutas.add("uva");
        frutas.add("laranja");

        System.out.println("Com for-each:");
        for (String fruta : frutas) {
            System.out.println(fruta);
        }

        System.out.println("Com Iterator, removendo a banana:");
        Iterator<String> it = frutas.iterator();
        while (it.hasNext()) {
            String fruta = it.next();
            if (fruta.equals("banana")) {
                it.remove();
            } else {
                System.out.println(fruta);
            }
        }

        System.out.println("Com ListIterator, de trás para frente:");
        ListIterator<String> lit = frutas.listIterator(frutas.size());
        while (lit.hasPrevious()) {
            System.out.println(lit.previous());
        }
    }
}
