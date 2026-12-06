public class Variables03 {

    public static void main(String[] args) {
        // Seis erros corrigidos:
        // 1. int intVar1 = true;   -> valor não combinava com o tipo
        // 2. intVar3 = 3;          -> faltava o tipo na declaração
        // 3. doublevAr2            -> grafia errada (maiúsculas/minúsculas)
        // 4. double doubleVar3 declarada duas vezes -> segunda virou reatribuição
        // 5. String stringVar1 = 11; -> String precisa de aspas
        // 6. doubleVar4 usada sem valor inicial -> recebeu 4.1
        boolean bool = true;
        int intVar1 = 1;
        int intVar2 = 2;
        int intVar3 = 3;
        double doubleVar1 = 1.1, doubleVar2 = 2.1, doubleVar3 = 0;
        doubleVar3 = 3.1;
        double doubleVar4 = 4.1;
        String stringVar1 = "11";
        String stringVar2 = "22";

        System.out.println("bool = " + bool);
        System.out.println("intVar1 = " + intVar1);
        System.out.println("intVar2 = " + intVar2);
        System.out.println("intVar3 = " + intVar3);
        System.out.println("doubleVar1 = " + doubleVar1);
        System.out.println("doubleVar2 = " + doubleVar2);
        System.out.println("doubleVar3 = " + doubleVar3);
        System.out.println("doubleVar4 = " + doubleVar4);
        System.out.println("stringVar1 = " + stringVar1);
        System.out.println("stringVar2 = " + stringVar2);
    }
}
