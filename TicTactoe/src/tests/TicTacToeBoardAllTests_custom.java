package tests;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import test.Points;
import tictactoe.Mark;
import tictactoe.TicTacToeBoard;
import tictactoe.TicTacToeBoardImpl_DeVaney;
import tictactoe.TicTacToeBoardImpl_Roggenbauer;

public class TicTacToeBoardAllTests_custom
{
	/**********************************************************************************************************************/
	@Points(value=5)
	@Test(timeout=3000)
	public void emptyBoardTest()
	{
		TicTacToeBoard studentBoard = new TicTacToeBoardImpl_DeVaney();
		final Mark EMPTY = null;
		for(int i = 0; i < TicTacToeBoard.ROW_COUNT; i++)
		{
			for(int j = 0; j < TicTacToeBoard.COLUMN_COUNT; j++)
			{
				assertTrue(studentBoard.getMark(i, j) == EMPTY);
			}
		}
	}	
	
	@Points(value=5)
	@Test(timeout=3000)
	public void oneSymbolTest()
	{	
		final int ROW = 0;
		final int COLUMN = 2;

		TicTacToeBoard studentBoard = new TicTacToeBoardImpl_DeVaney();
		studentBoard.setMark(ROW, COLUMN);
		assertEquals(Mark.X, studentBoard.getMark(ROW, COLUMN));
	}	
	
	@Points(value=5)
	@Test(timeout=3000)
	public void twoSymbolTest()
	{	
		final int ROW = 0;
		final int COLUMN = 2;

		TicTacToeBoard studentBoard = new TicTacToeBoardImpl_DeVaney();
		studentBoard.setMark(ROW, COLUMN);
		assertEquals(Mark.X, studentBoard.getMark(ROW, COLUMN));
		
		studentBoard.setMark(1, 1);
		assertEquals(Mark.O, studentBoard.getMark(1, 1));
	}	
	
	@Points(value=5)
	@Test(timeout=3000)
	public void diagonalWinner()
	{	
		final int ROW = 0;
		final int COLUMN = 2;

		TicTacToeBoard studentBoard = new TicTacToeBoardImpl_DeVaney();
		studentBoard.setMark(ROW, COLUMN);
		assertEquals(Mark.X, studentBoard.getMark(ROW, COLUMN));
		
		studentBoard.setMark(1, 2);
		assertEquals(Mark.O, studentBoard.getMark(1, 2));
		
		studentBoard.setMark(1, 1);
		assertEquals(Mark.X, studentBoard.getMark(1, 1));
		
		studentBoard.setMark(2, 1);
		assertEquals(Mark.O, studentBoard.getMark(2, 1));
		
		studentBoard.setMark(2, 0);
		assertEquals(Mark.X, studentBoard.getMark(2, 0));
		
		assertTrue(studentBoard.isGameOver());
		assertEquals(Mark.X, studentBoard.getWinner());
	}
	
	
	@Points(value=5)
	@Test(timeout=3000)
	public void noWinner()
	{	

		TicTacToeBoard studentBoard = new TicTacToeBoardImpl_DeVaney();
		studentBoard.setMark(0, 1);
		studentBoard.setMark(0, 0);
		studentBoard.setMark(1, 0);
		studentBoard.setMark(0, 2);
		studentBoard.setMark(2, 0);
		studentBoard.setMark(1, 1);
		studentBoard.setMark(1, 2);
		studentBoard.setMark(2, 1);
		studentBoard.setMark(2, 2);
		
		assertTrue(studentBoard.isGameOver());
		assertEquals(null, studentBoard.getWinner());
	}
	
	@Points(value=5)
	@Test(timeout=3000)
	public void checkTurn()
	{	

		TicTacToeBoard studentBoard = new TicTacToeBoardImpl_DeVaney();
		studentBoard.setMark(0, 1);
		studentBoard.setMark(0, 0);
		
		
		assertEquals(Mark.X, studentBoard.getTurn());
		assertEquals(false, studentBoard.isGameOver());
		assertEquals(null, studentBoard.getWinner());
	}
	
	
	
	@Points(value=5)
	@Test(timeout=3000)
	public void isGameOverTest()
	{	
		TicTacToeBoard studentBoard = new TicTacToeBoardImpl_DeVaney();
		for(int i = 0; i < TicTacToeBoard.ROW_COUNT; i++)
		{
			studentBoard.setMark(i, 0);
		}
		assertTrue(!studentBoard.isGameOver());
		for(int i = 0; i < TicTacToeBoard.ROW_COUNT; i++)
		{
			studentBoard.setMark(i, 1);
		}
		assertTrue(!studentBoard.isGameOver());
		studentBoard.setMark(0,2);
		assertTrue(studentBoard.isGameOver());
	}	
	
	
	// Additional Tests:
	
	@Points(value=5)
	@Test(timeout=3000)
	public void columnWinnerTest() {
	    TicTacToeBoard studentBoard = new TicTacToeBoardImpl_DeVaney();
	    studentBoard.setMark(0, 1); // X
	    studentBoard.setMark(0, 0); // O
	    studentBoard.setMark(1, 1); // X
	    studentBoard.setMark(1, 0); // O
	    studentBoard.setMark(2, 1); // X - completes column
	    assertTrue(studentBoard.isGameOver());
	    assertEquals(Mark.X, studentBoard.getWinner());
	}
	
	@Points(value=5)
	@Test(timeout=3000)
	public void rowWinnerTest() {
	    TicTacToeBoard studentBoard = new TicTacToeBoardImpl_DeVaney();
	    studentBoard.setMark(2, 0); // X
	    studentBoard.setMark(0, 0); // O
	    studentBoard.setMark(2, 1); // X
	    studentBoard.setMark(0, 1); // O
	    studentBoard.setMark(2, 2); // X - completes bottom row
	    assertTrue(studentBoard.isGameOver());
	    assertEquals(Mark.X, studentBoard.getWinner());
	}
	
	@Points(value=5)
	@Test(timeout=3000)
	public void fullBoardTieTest() {
	    TicTacToeBoard studentBoard = new TicTacToeBoardImpl_DeVaney();

	    // Fill board for a tie:
	    studentBoard.setMark(0, 0); // X
	    studentBoard.setMark(0, 1); // O
	    studentBoard.setMark(0, 2); // X
	    studentBoard.setMark(1, 1); // O
	    studentBoard.setMark(1, 0); // X
	    studentBoard.setMark(1, 2); // O
	    studentBoard.setMark(2, 1); // X
	    studentBoard.setMark(2, 0); // O
	    studentBoard.setMark(2, 2); // X

	    assertTrue(studentBoard.isGameOver());
	    assertEquals(null, studentBoard.getWinner());
	}
	
	@Points(value=5)
	@Test(timeout=3000, expected=AssertionError.class)
	public void setMarkOccupiedCellTest() {
	    TicTacToeBoard studentBoard = new TicTacToeBoardImpl_DeVaney();
	    studentBoard.setMark(1, 1);
	    // Attempt to place mark again in the same spot (should fail)
	    studentBoard.setMark(1, 1);
	}
	
	@Points(value=5)
	@Test(timeout=3000)
	public void turnAlternationTest() {
	    TicTacToeBoard studentBoard = new TicTacToeBoardImpl_DeVaney();

	    assertEquals(Mark.X, studentBoard.getTurn());  // First turn is X

	    studentBoard.setMark(0, 0);
	    assertEquals(Mark.O, studentBoard.getTurn());  // Then O

	    studentBoard.setMark(0, 1);
	    assertEquals(Mark.X, studentBoard.getTurn());  // Then back to X
	}
	
	@Points(value=5)
	@Test(timeout=3000)
	public void noMovesGetWinnerTest() {
	    TicTacToeBoard studentBoard = new TicTacToeBoardImpl_DeVaney();
	    assertEquals(null, studentBoard.getWinner());
	}
	
	@Points(value=5)
	@Test(timeout=3000)
	public void partialBoardNoWinnerTest() {
	    TicTacToeBoard studentBoard = new TicTacToeBoardImpl_DeVaney();

	    studentBoard.setMark(0, 0);
	    studentBoard.setMark(1, 1);
	    studentBoard.setMark(0, 1);
	    studentBoard.setMark(2, 2);

	    assertEquals(false, studentBoard.isGameOver());
	    assertEquals(null, studentBoard.getWinner());
	}
	
	@Points(value=5)
	@Test(timeout=3000)
	public void oppositeDiagonalWinnerTest() {
	    TicTacToeBoard studentBoard = new TicTacToeBoardImpl_DeVaney();

	    studentBoard.setMark(0, 0); // X
	    studentBoard.setMark(0, 1); // O
	    studentBoard.setMark(1, 1); // X
	    studentBoard.setMark(1, 0); // O
	    studentBoard.setMark(2, 2); // X - completes diagonal

	    assertTrue(studentBoard.isGameOver());
	    assertEquals(Mark.X, studentBoard.getWinner());
	}
	
	@Test
    public void testToStringOutput() {
        TicTacToeBoard board = new TicTacToeBoardImpl_DeVaney();

        // X |   |  
        // ---------
        //   | O |  
        // ---------
        // O |   | X

        board.setMark(0, 0); // X
        board.setMark(1, 1); // O
        board.setMark(2, 0); // X
        board.setMark(2, 2); // O (but turn should be O, so swap last two)
        
        // Reorder to preserve turn order
        board = new TicTacToeBoardImpl_DeVaney(); // reset
        board.setMark(0, 0); // X
        board.setMark(1, 1); // O
        board.setMark(2, 2); // X
        board.setMark(2, 0); // O

        String expected =
                "X| | \n" +
                "_____\n" +
                " |O| \n" +
                "_____\n" +
                "O| |X\n";

        String actual = board.toString();

        System.out.println("Expected:\n" + expected);
        System.out.println("Actual:\n" + actual);

        assertEquals(expected, actual);
    }
	
	
}