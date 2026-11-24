package breakBeispiel;

public class TestBreakLoops {

	public static void main(String[] args) {
		
		BreakLoops loops = new BreakLoops();
		int found = loops.search(5);
		loops.print(found);
		found = loops.search(0);
		loops.print(found);
		found = loops.search(10);
		loops.print(found);
	}
}
