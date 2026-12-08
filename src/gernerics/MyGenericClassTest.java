package gernerics;

public class MyGenericClassTest {

    public static void main(String[] args) {
        
        MyGenericClass<String> testMitString = new MyGenericClass<>("Hallo"); // Bei der Objekterzeugung kann nun jeder beliebige (Referenz-)Typ anstelle von T gesetzt werden. hier String und Integer
        System.out.println(testMitString.getValue());                         // Wertetypen können nicht verwendet werden. Klassendatentypen wie Konto Person usw gehen allerdings schon.

        MyGenericClass<Integer> testMitInteger = new MyGenericClass<>(42);
        System.out.println(testMitInteger.getValue());

    }

}
