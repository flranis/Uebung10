package h1;

public class H1_main {
	public static void main(String[] args) {

	}
	
	/**public static void main(String[] args) {
		Cell[] c = {new Cell(0,4), new Cell(1,1), new Cell(2,2), new Cell(2,3), new Cell(3,1), new Cell(3,2), new Cell(4,5)};
		Grid a = new Grid(c, 4, 5);
		
		for (int i = 0; i <= 2; i++) {
			gridAusgeben(a);
			a.computeNextGen();
		}
		
	}**/
	
	/**public static void gridAusgeben(Grid b) {
		for (int i = 0; i < b.getGridArray().length; i++) {
			for (int j = 0; j < b.getGridArray()[i].length; j++) {
				if (b.getGridArray()[i][j].isAlive() == true) {
					System.out.print(1);
				}
				else {
					System.out.print(0);
				}
			}
			System.out.println();
		}
		System.out.println();
	}**/
}
