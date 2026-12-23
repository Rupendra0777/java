package Week5lab;

public class ScrabbleBoardPrinterMain {

    public static void main(String[] args) {
        // 1. Create the 5x5 test board from the worksheet
        char[][] board = new char[][] {
            { '.', '.', 'W', '.', '.' },
            { '.', '.', 'O', '.', '.' },
            { '.', '.', 'R', '.', '.' },
            { 'H', 'E', 'L', 'L', 'O' },
            { '.', '.', 'D', '.', '.' }
        };

        // 2. Call the static printBoard method using the class name
        ScrabbleBoardPrinter.printBoard(board);
    }
}
