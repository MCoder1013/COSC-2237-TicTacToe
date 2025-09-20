package tictactoe;

public interface TicTacToeBoard
{
	public static final int ROW_COUNT = 3;
	public static final int COLUMN_COUNT = 3;
	
	public static final Mark EMPTY = null;
	
	//part of pre: 0 <= row < ROW_COUNT && 0 <= column < COLUMN_COUNT
	//part of post: rv == EMPTY <==> the (row, column) spot on the board is empty
	public Mark getMark(int row, int column);
	
	//part of pre: 0 <= row < ROW_COUNT && 0 <= column < COLUMN_COUNT
	//part of pre: getMark(row, column) == null
	//part of pre: !isGameOver()
	public void setMark(int row, int column);

	public static final Mark NO_ONES_TURN = null;
	
	//part of post: rv == NO_ONES_TURN <==> it is neither player's turn (i.e. game is over)
	public Mark getTurn();
	
	//part of post: See Tic-tac-toe rules in order to fill this out
	public boolean isGameOver();

	public static final Mark TIE = null;
	
	//part of pre: isGameOver()
	//part of post: rv == TIE <==> neither player won (i.e. the game ended in a tie)
	public Mark getWinner();
}