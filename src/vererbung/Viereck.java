package vererbung;

public class Viereck {
	
		
	protected int a, b, c, d;    	/* Seiten, wenn private kann die Kindklasse nicht darauf zugreifen -> Sichtbarkeit muss geändert werden. -> auf "protected" (es geht auch public, dann aber in allen Klassen aufrufbar)
								   Auf Objektvariablen und -methoden, die als protected deklariert wurden, kann in den Klassen einer Vererbungshierarchie zugegriffen werden.  */
		
	public Viereck(int a, int b, int c, int d) {
		this.a = a;
		this.b = b;
		this.c = c;
		this.d = d;
	}
	// Objektmethoden
	public int umfang() {
		return this.a + this.b + this.c + this.d;
	}
	public void print() {
		System.out.print(this.toString());
	    System.out.println(" Umfang des Vierecks : " + this.umfang());
	}
	@Override  // überschreiben der Objektmethode toString() der Klasse Object
	public String toString() {
	    return "[ a=" + this.a + ", b=" + this.b 
                + ", c=" + this.c + ", d=" + this.d + " ] ";
	}
	@ Override /* überschreiben der Objektmethode equals() der Klasse Object, weil ohne Überschreibung findet nur ein Referenzvergleich statt. Man möchte aber auch direkt die Objekte auf ihre Werte vergleichen.
	              Die Vorgehensweise zum Überschreiben sollte immer nach folgende Schema eingehalten werden. - siehe auch https://freiheit.f4.htw-berlin.de/prog1/object/#die-objektmethode-equals */
	public boolean equals(Object other) {
	    
	    if (other == null) return false;       // Null-Akzeptanz
	    if (this == other) return true;        // Reflexivität
	    if (this.getClass() != other.getClass()) return false;     // ungleich Typen/ Laufzeittypcheck
	    
	    // wenn wir hier die Methode noch nicht verlassen haben, dann
	    // wissen wir, dass other vom Laufzeittyp Viereck ist und auf ein Viereck-Objekt zeigt
	    
	    // jetzt kommt der eigentliche Objektvergleich auf Gleichheit damit wir ueberhaupt auf die
	    // Objektvariablen a, b, c, d von other zugreifen können, muessen wir es nach Viereck (Compilertyp) konvertieren.
	    Viereck otherV = (Viereck) other;  // explizite Typkonvertierung - rein formelle Sache für den Compiler (keine Datenänderung und keine Variablenänderung, nur Erzeugung ein spezifischeren Referenz)
	    return this.a==otherV.a && this.b==otherV.b && this.c==otherV.c  && this.d==otherV.d; // Attributsvergleich
	} 
	@Override
	public int hashCode() { // der Hashcode ist der Fingerabdruck im Heap-Speicher 
	    return this.a + this.b + this.c + this.d;  // Damit ist gegeben, dass wenn ein Viereck/Rechteck/Quadrat gleich ist, auch der Hashcode gleich ist.
	}
}
