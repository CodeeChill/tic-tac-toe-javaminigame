package model;

public class Board {
    int[][] positions;

    private Board() {
        positions = new int[3][3];
    }

    public static Board create() {
        return new Board();
    }

    public void isCellOccupied(int row, int col) {
        if (positions[row - 1][col - 1] != 0) {
            throw new IllegalArgumentException("Cell already occupied. Try again.");
        }
    }

    public void setCell(int row, int col, int player) {
        positions[row - 1][col - 1] = player;
    }

    public boolean isWinner(int currentPlayer) {
        for (int i = 0; i < 3; i++) {
                if ((positions[i][0] == currentPlayer && positions[i][1] == currentPlayer && positions[i][2] == currentPlayer) ||
                    (positions[0][i] == currentPlayer && positions[1][i] == currentPlayer && positions[2][i] == currentPlayer)) {
                    return true;
                }
            }

        if ((positions[0][0] == currentPlayer && positions[1][1] == currentPlayer && positions[2][2] == currentPlayer) ||
            (positions[0][2] == currentPlayer && positions[1][1] == currentPlayer && positions[2][0] == currentPlayer)) {
            return true;
        }

        return false;
    }

    public void print() {
        for (int i = 0; i < positions.length; i++) {
            for (int j = 0; j < positions[i].length; j++) {
                System.out.print(" ");
                var position = positions[i][j];
                System.out.print(position == 0 ? " " : position == 1 ? "X" : "O");
                System.out.print(" ");
                if (j != positions[i].length - 1) {
                    System.out.print("|");
                }
            }
            System.out.println();
            if (i != positions.length - 1) {
                System.out.println("___|___|___");
            } else {
                System.out.println("   |   |   ");
            }
        }
    }
}
