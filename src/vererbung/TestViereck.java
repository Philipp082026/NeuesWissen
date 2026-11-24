// Enthält Beispiele zu wichtige Methoden der Klasse Object (getClass(), toString(), equals(), hashCode(), clone()) , instanceof

package vererbung;

public class TestViereck {

	public static void main(String[] args) {
		
		System.out.printf("%n%n------- Objekte von Viereck erzeugen ------------%n%n");
		Viereck v1 = new Viereck(10,20,30,40);
	    v1.print();
	    // System.out.println("Flaecheninhalt des Vierecks " + v1.flaecheninhalt());    // existiert nicht!!!

	    Viereck v2 = new Viereck(15,20,25,20);
	    v2.print();
	    
	    System.out.printf("%n%n------- Objekte von Rechteck erzeugen ------------%n%n");
	    Rechteck r1 = new Rechteck(10, 20);
        r1.print();		// Objektmethode print() hat Rechteck von Viereck geerbt.
        System.out.println("Umfang des Rechtecks : " + r1.umfang());
        System.out.println("Flaecheninhalt des Rechtecks " + r1.flaecheninhalt());
        System.out.println();
        
        Rechteck r2 = new Rechteck(20, 30);
        r2.print();
        System.out.println("Umfang des Rechtecks : " + r2.umfang());
        System.out.println("Flaecheninhalt des Rechtecks " + r2.flaecheninhalt());
	    
        System.out.printf("%n%n------- Objekte von Quadrat erzeugen ------------%n%n");
        Quadrat q1 = new Quadrat(30);
        q1.print();

        Quadrat q2 = new Quadrat(40);
        q2.print();
        
        System.out.printf("%n%n---------------------------- explizite Typkonvertierung eigener Datentypen / Vererbung --------------------------%n%n");
        Viereck v = new Rechteck(10, 20);   // Methode für die Berechnung des Flächeninhalts existiert in der Klasse Viereck nicht/ Aufruf muss breits zur Compilezeit möglich sein.
        Rechteck r = (Rechteck)v;           // geht, weil der Laufzeittyp Rechteck ist / Variable v wird gecastet
        System.out.println(r.flaecheninhalt());     // geht, weil der Compilertyp von r Rechteck ist
        
        
        System.out.printf("%n%n--------------------------- getClass() -----------------------%n%n");
        // ermittelt die Klasse eines Objektes
        Viereck[] va = new Viereck[3];
        va[0] = new Viereck(10,20,30,40);       // Compilertyp von va[0] ist Viereck, Laufzeittyp ist Viereck
        va[1] = new Rechteck(10, 20);           // Compilertyp von va[1] ist Viereck, Laufzeittyp ist Rechteck
        va[2] = new Quadrat(15);                // Compilertyp von va[2] ist Viereck, Laufzeittyp ist Quadrat

        System.out.println(va[0].getClass());   // Viereck
        System.out.println(va[1].getClass());   // Rechteck
        System.out.println(va[2].getClass());   // Quadrat
        
        Object o1 = new Viereck(10,20,30,40);   // Compilertyp von o1 ist Object, Laufzeittyp ist Viereck
        System.out.println(o1.getClass());      // Viereck
        
        System.out.printf("%n%n------------------------------- instanceof --------------------------------%n%n");
        
        Object o = new Quadrat(15); // Compilertyp Object, Laufzeittyp Quadrat
        if(o instanceof Object)     // true
        {
            System.out.println("o ist vom Typ Object");
        }
        if(o instanceof Viereck)    // true
        {
            System.out.println("o ist vom Typ Viereck");
        }
        if(o instanceof Rechteck)   // true
        {
            System.out.println("o ist vom Typ Rechteck");
        }
        if(o instanceof Quadrat)    // true
        {
            System.out.println("o ist vom Typ Quadrat");
        }
        
        System.out.printf("%n%n------------------------------- equals() --------------------------------%n%n");
        
        Viereck v3 = new Viereck(10,20,30,40);
        Viereck v4 = new Viereck(10,20,30,40);
        Viereck v5 = new Viereck(11,22,33,44);

        System.out.println(v3.equals(v4));  // true
        System.out.println(v3.equals(v3));  // true
        System.out.println(v4.equals(v3));  // true
        System.out.println(v3.equals(v5));      // false
        System.out.println(v3.equals(null));    // false - hier jeweils equals-Methode der Klasse Viereck
        
        Quadrat q3 = new Quadrat(30);
        System.out.println(q1.equals(q3)); // ergibt true, da jeweils a = 30 , hier equals()-Methode der Klasse Viereck
        System.out.println(q1.hashCode() + "und" + q3.hashCode());
	}
}


