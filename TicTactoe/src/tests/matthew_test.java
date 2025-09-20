package tests;

import org.junit.Test;

import tictactoe.Mark;
import tictactoe.TicTacToeBoard;
import tictactoe.TicTacToeBoardImpl_DeVaney;

public class matthew_test {

	 private void printBoard(TicTacToeBoard board) {
	        System.out.println("Current board:");
	        for (int row = 0; row < TicTacToeBoard.ROW_COUNT; row++) {
	            for (int col = 0; col < TicTacToeBoard.COLUMN_COUNT; col++) {
	                Mark mark = board.getMark(row, col);
	                String symbol = mark == null ? "." : mark.toString();
	                System.out.print(symbol + " ");
	            }
	            System.out.println();
	        }
	        System.out.println();
	    }

	    
	    @Test
	    public void manualDebugTest() {
	        TicTacToeBoardImpl_DeVaney board = new TicTacToeBoardImpl_DeVaney();

	        // Apply a few moves
	        board.setMark(0, 0); // X
	        board.setMark(1, 1); // O
	        board.setMark(0, 1); // X
	        board.setMark(2, 2); // O
	        board.setMark(0, 2); // X

	        printBoard(board);
	        
	        System.out.println("getMark(0, 0): " + board.getMark(0, 0)); // X
	        System.out.println("getMark(1, 1): " + board.getMark(1, 1)); // O
	        System.out.println("getMark(2, 2): " + board.getMark(2, 2)); // O
	        System.out.println("getMark(1, 0): " + board.getMark(1, 0)); // null

	        System.out.println("Current turn: " + board.getTurn());
	        System.out.println("Is game over? " + board.isGameOver());
	        System.out.println("Winner: " + board.getWinner());
	    }
	}

