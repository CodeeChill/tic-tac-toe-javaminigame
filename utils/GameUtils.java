package utils;

public class GameUtils {

    public static String getSimbol() {
        try {
            var simbol = ScannerUtils.ask("Choose a simbol X or O").toUpperCase();
            validateSymbol(simbol);
            return simbol;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return getSimbol();
        }
    }

    public static void validateSymbol(String simbol) {
        if (!simbol.equals("X") && !simbol.equals("O")) {
            throw new IllegalArgumentException(simbol + " is not supported");
        }
    }

    public static String[] getParts(String input) {
        String[] parts = input.split(" ");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Invalid input. Please enter row and column separated by a space: ");
        }
        return parts;
    }

    public static Integer getNumeric(String part) {
        try {
            return Integer.parseInt(part);
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid input. Please enter numeric values for row and column: ");
        }  
    }

    public static void validateMove(int row, int col) {
        if (row < 1 || row > 3 || col < 1 || col > 3) {
            throw new IllegalArgumentException("Invalid move. Row and column must be between 1 and 3.");
        }
    }
    
}
