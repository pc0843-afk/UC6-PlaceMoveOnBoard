public class TicTacToe {

    public static void main(String[] args) {

        char[][] board = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
        };

        int row = 1;
        int col = 1;
        char symbol = 'X';

        // Check move
        if(board[row][col] == ' ') {

            board[row][col] = symbol;

            System.out.println("Move placed!");

        } else {

            System.out.println("Cell already occupied!");
        }

        // Print board
        printBoard(board);
    }

    public static void printBoard(char[][] board) {

        for(int i = 0; i < 3; i++) {

            for(int j = 0; j < 3; j++) {

                System.out.print(board[i][j] + " ");
            }

            System.out.println();
        }
    }
}