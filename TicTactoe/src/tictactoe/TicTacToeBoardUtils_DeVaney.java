package tictactoe;

public class TicTacToeBoardUtils_DeVaney {
	public static final int ROW_COUNT = 3; 
	public static final int COLUMN_COUNT = 3; 
	
	public static int findIndexOnBoard(int row, int col) { 
		return row * COLUMN_COUNT + col; 
	}
}
