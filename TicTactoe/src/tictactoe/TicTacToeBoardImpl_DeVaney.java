package tictactoe;

public class TicTacToeBoardImpl_DeVaney extends TicTacToeBoardAbstract
{	
	public TicTacToeBoardImpl_DeVaney()
	{
		final int CELL_COUNT = ROW_COUNT * COLUMN_COUNT; 
		// initializes movesArray with proper number of Cells
		movesArray = new int[CELL_COUNT];
		// makes every value in moves array equivlant to NO MOVE
		for(int i = 0; i < CELL_COUNT; i++) 
		{
			movesArray[i] = NO_MOVE;
		}
	}
	
	public Mark getMark(int row, int column)
	{	
		boolean rowInRange = 0 <= row && row < ROW_COUNT;
		boolean colInRange = 0 <= column && column < COLUMN_COUNT;
		
		assert  rowInRange : "the row is not in range"; 
		assert colInRange : "the column is not in range";
		
		Mark RV = EMPTY; 
		
		
		int target = TicTacToeBoardUtils_DeVaney.findIndexOnBoard(row, column);	
		for(int i = 0; i < movesArray.length; i++) 
		{
		
			
			if(movesArray[i] == target)
			{
				// checks if it is odd or even
				if(i % 2 == 1)
				{
					RV = Mark.O;
					break;
				}
				else if(i % 2 == 0){
					RV = Mark.X;
					break;
				}
			}
		}
		
		
		return RV; 
	}

	public Mark getTurn()
	{
		Mark RV = EMPTY; 
		
		
		for(int numTurns = 0; numTurns < movesArray.length; numTurns++) 
		{
			if(movesArray[numTurns] == -1) {
				 
				if(numTurns % 2 == 1) 
				{
					RV = Mark.O;
					break;
				}
				else if (numTurns % 2 == 0) {
					RV =  Mark.X;
					break;
				}
			}
		}
		return RV;
	}

	public Mark getWinner()
	{
		
		
		Mark RV = TIE; 
		
		// chekc for victory in rows
		for(int row = 0; row < ROW_COUNT; row++)
		{
			Mark rowOne = getMark(row, 0);
			Mark rowTwo = getMark(row, 1); 
			Mark rowThree = getMark(row, 2); 
			
			if(rowOne != EMPTY && rowOne == rowTwo && rowTwo == rowThree) {
				RV = rowOne; 
			}
		}
		
		// check for victory through the columns 
		for(int col = 0; col < COLUMN_COUNT; col++)
		{
			Mark colOne = getMark(0, col);
			Mark colTwo = getMark(1, col); 
			Mark colThree = getMark(2, col); 
			
			if(colOne != EMPTY && colOne == colTwo && colTwo == colThree) {
				RV = colOne; 
			}
		}
		
		// chekcs for victory in diagnols
		
		Mark center = getMark(1,1);
		if(center != EMPTY) 
		{
			if((center == getMark(0,2) && center == getMark(2,0)) || (center == getMark(0,0) && center == getMark(2,2)))
			{
				RV = center; 
			}
		}
		
		
		return RV; 
	}

	public boolean isGameOver()
	{
		boolean RV = true; 
		
		if(getWinner() == EMPTY) {
			
		
			for(int value : movesArray) 
			{
				if(value == -1)
				{
				RV = false; 
				break;
				}
		
			}
		}
		return RV; 
	}

	public void setMark(int row, int column)
	{
		boolean openLocation = getMark(row, column) == EMPTY;
		assert !isGameOver() : "the game is already over"; 
		assert openLocation : " that is not a valid location";
		
		int index = TicTacToeBoardUtils_DeVaney.findIndexOnBoard(row, column);
		
		
		for(int i = 0; i < movesArray.length; i++)
		{
			if(movesArray[i] == -1)
			{
				movesArray[i] = index;
				break;
			}
		}
	}
	
	@Override
	public String toString() {
		String RV = "";
		
		for(int row = 0; row < ROW_COUNT; row++) 
		{
			for(int col = 0; col < COLUMN_COUNT; col++)
			{
				Mark mark = getMark(row, col); 
				
				if(mark == null) 
				{
					RV += " "; 
				}
				else if(mark == Mark.X) 
				{
					RV += "X";
				}
				else if(mark == Mark.O)
				{
					RV += "O"; 
				}
				
				if(col < COLUMN_COUNT -1)
				{
					RV += "|"; 
				}
			}
			
			if(row < ROW_COUNT - 1) 
			{
				RV += "\n_____\n";
			}
		}
		return RV; 
	}
	
	
}
