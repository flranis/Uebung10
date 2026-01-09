package h2;

public class Spielstein {
	private int currentRow;
	private int currentCol;
	private Spielbrett brett;

	public int getCurrentRow() {
		return currentRow;
	}

	public void setCurrentRow(int currentRow) {
		this.currentRow = currentRow;
	}

	public int getCurrentCol() {
		return currentCol;
	}

	public void setCurrentCol(int currentCol) {
		this.currentCol = currentCol;
	}

	public Spielbrett getBrett() {
		return brett;
	}

	public void setBrett(Spielbrett brett) {
		this.brett = brett;
	}

	public Spielstein(Spielbrett brett, int indexRow, int indexCol) {
		this.currentRow = indexRow;
		this.currentCol = indexCol;
		this.brett = brett;
	}
	
	private boolean movesOut() { 
		Feld[][] spielbrett = brett.getBrett();
		if (currentRow == 0 && spielbrett[0][currentCol].getDirection() == 'U') {
			return true;
		}
		if (currentRow == brett.getDim()-1  && spielbrett[brett.getDim()-1][currentCol].getDirection() == 'D') {
			return true;
		}
		if (currentCol == 0 && spielbrett[currentRow][0].getDirection() == 'L') {
			return true;
		}
		if (currentCol == brett.getDim()-1 && spielbrett[currentRow][brett.getDim()-1].getDirection() == 'U') {
			return true;
		}
		return false;
	}
	
	public void go(int n) { 
		for (int i = 1; i <= n; i++) {
			Feld besetzt = brett.getBrett()[currentRow][currentCol];	
			if (movesOut() == false && besetzt.isBoese() == false) {
				if (besetzt.getDirection() == 'U') {
					currentRow--;
				}
				if (besetzt.getDirection() == 'D') {
					currentRow++;
				}
				if (besetzt.getDirection() == 'L') {
					currentCol--;
				}
				if (besetzt.getDirection() == 'R') {
					currentCol++;
				}
			}
			
		}
	}
	
	
}
