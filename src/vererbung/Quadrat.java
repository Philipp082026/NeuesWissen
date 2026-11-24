package vererbung;

public class Quadrat extends Rechteck { 	// Klasse Quadrat erbt von der Klasse Rechteck und somit auch von der Klasse Viereck
	
	public Quadrat(int seite) {
		
		super(seite, seite); 	// Aufruf des Konstruktors von Rechteck
	}
	
	@Override
	public void print() {
		System.out.print("[ a=" + this.a + ", b=" + this.b + ", c=" + this.c + ", d=" + this.d + " ]");
		System.out.print(" Umfang des Quadrats : " + this.umfang());
		System.out.println(" Flaecheninhalt des Quadrats : " + this.flaecheninhalt());
	}
	

}
