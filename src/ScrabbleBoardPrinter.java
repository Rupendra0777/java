package Week5lab;

public class ScrabbleBoardPrinter {

    public static void printBoard(char[][] board) {
        int size = board.length;

        // 1. Build the horizontal border: +-----------+
        String border = "+";
        for (int i = 0; i < (size * 2) + 1; i++) {
            border += "-";
        }
        border += "+";

        // 2. Print top border
        System.out.println(border);

        // 3. Print each row of the board
        for (int row = 0; row < size; row++) {
            System.out.print("|");
            for (int col = 0; col < size; col++) {
                System.out.print(" " + board[row][col]);
            }
            System.out.println(" |");
        }

        // 4. Print bottom border
        System.out.println(border);
    }
}
