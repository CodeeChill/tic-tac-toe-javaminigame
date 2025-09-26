package model;

import utils.GameUtils;
import static utils.ScannerUtils.*;

public class Game {

    private String player1;
    private String player2;
    private int currentPlayer;
    private int moves;
    Board board;

    private Game() {
        board = Board.create();
        moves = 0;     
        player1 = GameUtils.getSimbol();
        player2 = player1.equals("X") ? "O" : "X";
        currentPlayer = player1.equals("X") ? 1 : 2;
    }

    public static void start() {
        var game = new Game(); 
        game.startGame();
    }

    private void startGame() {
        board.print();
        while (hasMoreMoves()) {
            String input = ask("Player " + currentPlayerSimbol() + ", enter your move (row and column): ");
            try {
                String[] parts = GameUtils.getParts(input);

                int row = GameUtils.getNumeric(parts[0]);
                int col = GameUtils.getNumeric(parts[1]);

                GameUtils.validateMove(row, col);
                board.isCellOccupied(row, col);

                board.setCell(row, col, currentPlayer);
            } catch (Exception e) {
                System.out.println(e.getMessage());
                continue;
            }            
            board.print();
            addMove();

            //Check for a win
            if (board.isWinner(currentPlayer)) {
                System.out.println("Player " + currentPlayerSimbol() + " wins!");
                return;
            }

            if (isDraw()) {
                System.out.println("It's a draw!");
                return;
            }

            switchPlayer(); //Switch player
        }
    }

    private void addMove() {
        moves++;
    }

    private boolean isDraw() {
        return moves == 9;
    }

    private boolean hasMoreMoves() {
        return moves < 9;
    }

    private void switchPlayer() {
        currentPlayer = currentPlayer == 1 ? 2 : 1;
    }

    private String currentPlayerSimbol() {
        return currentPlayer == 1 ? "X" : "O";
    }
    
}
