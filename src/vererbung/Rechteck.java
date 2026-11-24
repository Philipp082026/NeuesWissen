package vererbung;

// public class Kindklasse extends Elternklasse { } : Das Schlüsselwort extends wird verwendet, um die Kindklasse von der Elternklasse erben zu lassen.
// In Java kann eine Klasse nur von genau einer Klasse erben. Mehrfachvererbung (das Erben von mehreren Klassen) ist nicht möglich. 
// Wird in Java ein Objekt einer Kindklasse erzeugt, wird auch immer ein Objekt der Elternklasse erzeugt. 

public class Rechteck extends Viereck {  // hier: Kindklasse: Rechteck, Elternklasse: Viereck -> Rechteck hat alle Eigenschaften von Viereck geerbt.
	
	// Klassenvariablen werden von der Klasse FAhrzeug geerbt
	
	public Rechteck(int laenge, int breite) {	/* Wenn wir in einer Kindklasse einen Konstruktor definieren, sollten wir immer explizit den Konstruktor der Elternklasse aufrufen (mithilfe von super()). 
												   Dieser Aufruf muss die erste Anweisung innerhalb des Konstruktors sein! */
												
		super(laenge, breite, laenge, breite);	// Aufruf des Konstruktors von Viereck (Elternklasse) mit dem Wort super
	}
	/* Wenn man eine Kindklasse instanziiert, wird im Arbeitsspeicher (Heap) nur ein einziges, zusammenhängendes Objekt erzeugt. Da dieses Kind-Objekt jedoch durch die Vererbung auch alle Eigenschaften (Attribute) 
	 * der Elternklasse in sich trägt, müssen diese geerbten Eigenschaften direkt beim Erzeugen initialisiert werden.
	 * Das Schlüsselwort super() ist kein Befehl zum Erzeugen eines Eltern-Objekts, sondern schlichtweg der Aufruf des Konstruktors der Elternklasse. Es sagt der Java Virtual Machine: 
	 * "Bevor du die spezifischen Eigenschaften der Kindklasse initialisierst, führe bitte zuerst die Bauanleitung der Elternklasse aus, um die geerbten Eigenschaften in diesem einen Objekt korrekt vorzubereiten."
	 * Ist in der Elternklasse kein parameterloser Konstruktor (Standardkonstruktor) vorhanden, weiß Java nicht, mit welchen Werten es die geerbten Attribute initialisieren soll. 
	 * Daher zwingt dich der Compiler, super(...) mit den passenden Parametern explizit als allererste Anweisung in den Konstruktor der Kindklasse zu schreiben, um den existierenden parametrisierten Eltern-Konstruktor aufzurufen. */
	
	// eine neue Objektmethode mit einer spetiellen Eigenschaft für Rechteck, diese gilt nicht für Viereck
	public int flaecheninhalt() {
		return this.a * this.b;  	// // Zugriff moeglich wegen protected in Viereck
	}
	
	// Objektmethode print() von Viereck in Rechteck überschreiben mit @Override
	/* Der Compiler prüft nun, ob wir die Methode überhaupt so geerbt haben, wie wir sie überschreiben, d.h. es wird überprüft, ob:
	   - der Name der Methode korrekt ist
	   - die Anzahl und die Typreihenfolge der Parameter mit der geerbten Methode übereinstimmen (die Namen der Parameter sind egal)
	   - der Rückgabetyp der Methode mit der geerbten Methode übereinstimmt (der kann innerhalb der Vererbungshierarchie geändert werden)
	   - die Sichtbarkeit nicht eingeschränkt wird
	 */
	@Override
	public void print() {
		System.out.print("[ a=" + this.a + ", b=" + this.b + ", c=" + this.c + ", d=" + this.d + " ]");
		System.out.print(" Umfang des Rechtecks : " + this.umfang());
		System.out.println(" Flaecheninhalt des Rechtecks : " + this.flaecheninhalt());
	}
}
