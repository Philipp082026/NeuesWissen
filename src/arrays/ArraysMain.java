package arrays; // Programmieren 1 (Freiheit) - Algorithmen über Arrays - Umgang (Rechnen, Auslesen, usw) mit Arrays

public class ArraysMain {
    
    // Methode mit einem int - Array als Parameter
    public static void printArray(int[] a) {
        for (int index = 0; index < a.length; index++) 
            System.out.print(a[index] + " ");
        System.out.println();
    }
    // fast gleiche Methode nur mit Klammern und Kommas, und Abfrage, ob Arraylänge größer 0
    public static void printArrayMitEckigenKlammernUndKommas(int[] a)
    {
        System.out.print("[ ");
        for (int index = 0; index < a.length-1; index++)
            System.out.print(a[index] + ", ");       
        if (a.length > 0)
            System.out.print(a[a.length-1]);
        System.out.println(" ]");
    }
    // fast gleiche Methode, nur die Ausgabe erfolgt nicht in die Konsole, sondern über den Rückgabetyp
    public static String printArrayUndAusgabeUeberDenRueckgabetyp(int[] a) {
        String zeile = "[ ";
        for (int index = 0; index < a.length-1; index++)
            zeile = zeile + a[index] + ", ";
        if (a.length > 0)
            zeile = zeile + a[a.length-1];
        return zeile + " ]";
    }
    // Methode zum Prüfen, ob ein Array leer ist, wird benutzt bevor die Methode getMAximum() aufgerufen wird
    public static boolean isEmpty(int[] a) {
        return (a.length != 0);
    }
    // Methode zum Ermitteln den Maximums eines int-Arrays
    public static int getMaximum(int[] a) {
        int currentMaximum = a[0];  
        for (int index = 1; index < a.length; index++) {
            if(a[index]>currentMaximum)
                currentMaximum = a[index];
        }       
        return currentMaximum;
    }
    // Methode zum Vergleich zweier Arrays auf ihre int-Werte
    public static boolean areEqual(int[] a, int[] b) {   
        boolean areEqual = true;
        if(a.length != b.length)
            areEqual = false;
        for(int index=0; index < a.length && areEqual; index++) {
            if(a[index]!=b[index])
                areEqual = false;
        }
        return areEqual;
    }
    // Methode zum Ermitteln der Summe aller Werte eines int-Arrays
    public static int summeIntArray(int[] array) {
        int summe = 0;
        for (int i = 0; i < array.length; i++)
            summe = summe + array[i];
        return summe;
    }
    // Methode zum Ermitteln des Durchschnitts aller Werte eines int-Arrays
    public static double durchschnitt(int[] array) {
        double durchschnitt = summeIntArray(array) / (double) array.length;
        return durchschnitt;       
    }
    
    public static void main(String[] args) {
        
        int length = 20;
        int[] fibonacci = new int[length];
        fibonacci[0] = 0;
        fibonacci[1] = 1;
        for(int index=2; index<fibonacci.length; index++)
        {
            fibonacci[index] = fibonacci[index-1] + fibonacci[index-2];
        }
        
        System.out.println("----------------- unterschiedliche Arrayausgabemethoden ----------------");
        printArray(fibonacci);
        printArrayMitEckigenKlammernUndKommas(fibonacci);
        System.out.println(printArrayUndAusgabeUeberDenRueckgabetyp(fibonacci));
        if (isEmpty(fibonacci))
            System.out.println(getMaximum(fibonacci));
        System.out.println();
        
        System.out.println("------------------------ Vergleich von Arrays --------------------------");
        int[] arr1 = {8, 9, 2, 3, 7, 4, 1, 0, 9, 6 };
        int[] arr2 = {8, 9, 2, 3, 7, 4, 1, 0, 9, 6 };
        int[] arr3 = {8, 9, 2, 3, 7, 5, 1, 0, 9, 6 };
        int[] arr4 = {8, 9, 2 };
        int[] arr5 = {8, 9, 2, 3 };
        System.out.println(areEqual(arr5, arr1));
        System.out.println(areEqual(arr2, arr4));
        System.out.println(areEqual(arr3, arr3));
        System.out.println();
        
        System.out.println(summeIntArray(arr5));
        System.out.println(durchschnitt(arr5));
    }
}
