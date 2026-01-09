package h1;

public class Grid {

	private Cell[][] gridArray;

	public Cell[][] getGridArray() {
		return gridArray;
	}

	public void setGridArray(Cell[][] gridArray) {
		this.gridArray = gridArray;
	}
	
	public Grid(Cell[] cells, int gridRows, int gridCols) {
		gridArray = new Cell[gridRows][gridCols];
		for (int i = 0; i < gridArray.length; i++) {
			for (int j = 0; j < gridArray[i].length; j++) {
				gridArray[i][j] = new Cell(i, j, false);
			}
		}		
		for (Cell g : cells) {
			if (g.getIndexRow() >= 0 && g.getIndexCol() >= 0 && g.getIndexRow() < gridRows && g.getIndexCol() < gridCols) {
				gridArray[g.getIndexRow()][g.getIndexCol()].setAlive(true);
			}			
		}		
		for (int i = 0; i < gridArray.length; i++) {
			for (int j = 0; j < gridArray[i].length; j++) {
				gridArray[i][j].countLivingNeighbors(gridArray);
			}
		}
	}
	
	public void computeNextGen() {	
		for (int i = 0; i < gridArray.length; i++) {
			for (int j = 0; j < gridArray[i].length; j++) {
				gridArray[i][j].countLivingNeighbors(gridArray);
			}
		}
		for (int i = 0; i < gridArray.length; i++) {
			for (int j = 0; j < gridArray[i].length; j++) {
				if (gridArray[i][j].isAliveNextGen() == true) {
					gridArray[i][j].setAlive(true);
				}
				else {
					gridArray[i][j].setAlive(false);
				}
			}
		}
		for (int i = 0; i < gridArray.length; i++) {
			for (int j = 0; j < gridArray[i].length; j++) {
				gridArray[i][j].countLivingNeighbors(gridArray);
			}
		}
	}
	
	public void computeGeneration(int n) {	
		for (int i = 1; i <= n; i++) {
			computeNextGen();
		}
	}
}
