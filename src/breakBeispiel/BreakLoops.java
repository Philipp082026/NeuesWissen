package breakBeispiel;

public class BreakLoops {
	
	private int[] werte = new int[7];
	
	public BreakLoops() {
		fill();
	}
	
	private void fill() {
		for (int index = 0; index < werte.length; index++) {
			werte[index] = 10 - index;   // werte werden von 10 rückwärts in das Array eingetragen
		}
	}
	public int search(final int value) {  	// Diese Methode sucht in dem Array "werte" nach einer bestimmten Zahl, wird als Parameter übergeben (value).
		int index;
		for(index = 0; index < werte.length; index++) {
			if (werte[index] == value) 
				break;
		}
		return index;	
	}
	public void print(int found) { 	// Diese Methode gibt den Wert einer bestimmten Speicherstelle in der Konsole aus.
		if (found < werte.length)
			System.out.println("werte[" + found + "] = " + werte[found]);
	}
}
